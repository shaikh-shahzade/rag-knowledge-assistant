package com.org.assistance_app.serviceImpl;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.org.assistance_app.document.DocumentProcessingServiceImpl;
import com.org.assistance_app.entity.Department;
import com.org.assistance_app.entity.DocumentData;
import com.org.assistance_app.entity.DocumentStatus;
import com.org.assistance_app.entity.User;
import com.org.assistance_app.exception.DocumentException;
import com.org.assistance_app.repository.DocumentRepository;
import com.org.assistance_app.service.DocumentService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DocumentServiceImpl implements DocumentService {

    private final DocumentPersistenceService documentPersistenceService;

    private final DocumentProcessingServiceImpl documentProcessingService;

    private final DocumentRepository documentRepository;

    private String storageType;

    public DocumentServiceImpl(
            DocumentPersistenceService documentPersistenceService,
            DocumentProcessingServiceImpl documentProcessingService,
            DocumentRepository documentRepository,
            @Value("${storage.type}") String storageType) {
        this.documentPersistenceService = documentPersistenceService;
        this.documentProcessingService = documentProcessingService;
        this.documentRepository = documentRepository;
        this.storageType = storageType;
    }

    @Override
    public DocumentData processDocument(MultipartFile file, User user, Department department) {

        // 1. Validate File
        validateFile(file);

        String filename = file.getOriginalFilename();
        String extension = getExtension(filename);

        String generatedFileName = String.format("%s_%s.%s", filename, UUID.randomUUID().toString(), extension);

        // Step 2: Create document entry in DB
        DocumentData uploadedDocument = DocumentData.builder().filename(generatedFileName).fileType(extension)
                .contentType(file.getContentType()).fileSize(file.getSize()).status(DocumentStatus.PROCESSING)
                .extractedDocuments(0).totalChunks(0).storageKey(generatedFileName).storageType(storageType)
                .uploadedBy(user). department(department)
                .build();

        uploadedDocument = documentRepository.save(uploadedDocument);

        // 3. upload Document to any storage Type
        String storageKey = generatedFileName;

        try {
            documentPersistenceService.upload(uploadedDocument.getId(), storageType, storageKey, file.getBytes(),
                    extension);
        } catch (IOException ex) {
            log.error(ex.toString());
            throw new DocumentException(ex.getMessage(), HttpStatus.FAILED_DEPENDENCY);
        }

        // start RAG pipeline
        return documentProcessingService.processDocument(file, uploadedDocument);
    }

    @Override
    public List<DocumentData> getAllDocuments(User user) {
        List<DocumentData> documents = documentRepository.findByStatusAndAndDepartmentIn(DocumentStatus.COMPLETED, user.getAssignedDepartments());
        return documents;
    }

    @Override
    public void deleteDocument(Long documentId, User user) {

        validateDepartmentAccess(documentId, user);

        documentPersistenceService.delete(documentId);
        documentProcessingService.deleteDocumentChunks(documentId);
    }

    
    @Override
    public ResponseEntity<InputStreamResource> generateDownloadURL(Long documentId, User user) {
        
        validateDepartmentAccess(documentId, user);
        return documentPersistenceService.download(documentId);
    }

    private void validateDepartmentAccess(Long documentId, User user) {
        if(!user.getAssignedDepartments().contains(documentRepository.findById(documentId).get().getDepartment()))
            throw new DocumentException("Document outside your Department", HttpStatus.FORBIDDEN);
    }

    private void validateFile(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Please upload a valid document");
        }

        if (file.getSize() > 20 * 1024 * 1024) {
            throw new IllegalArgumentException("Maximum file size allowed is 20 MB");
        }

        String filename = file.getOriginalFilename();

        if (filename == null || !filename.matches("(?i)^.+\\.(pdf|txt|md|docx)$")) {

            throw new IllegalArgumentException("Supported formats: PDF, TXT, MD, DOCX");
        }
    }

    private String getExtension(String filename) {

        return filename.substring(filename.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
    }

    @Override
    public List<DocumentData> processMultipleDocument(List<MultipartFile> file, User user , Department department) {

        return file.stream().map(f -> this.processDocument(f, user, department)).collect(Collectors.toList());
    }

}
