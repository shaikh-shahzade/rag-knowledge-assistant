package com.org.assistance_app.serviceImpl;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.org.assistance_app.document.DocumentStorageFactory;
import com.org.assistance_app.entity.DocumentData;
import com.org.assistance_app.entity.DocumentStatus;
import com.org.assistance_app.exception.DocumentException;
import com.org.assistance_app.repository.DocumentRepository;
import com.org.assistance_app.service.DocumentStorageService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class DocumentPersistenceService {

    private final DocumentStorageFactory storageFactory;
    private final DocumentRepository documentRepository;

   
    
    // Upload document asynchronously.
    @Async("documentUploadExecutor")
    public CompletableFuture<Void> upload(
            Long documentId,
            String storageType,
            String storageKey,
            byte[] content,
            String contentType) {

        DocumentData document = getDocument(documentId);

        try (InputStream inputStream = new ByteArrayInputStream(content)) {

            DocumentStorageService storage
                    = storageFactory.getStorage(storageType);

            storage.store(
                    storageKey,
                    inputStream,
                    content.length,
                    contentType
            );

            document.setStatus(DocumentStatus.UPLOADED);
 
            documentRepository.updateStatusById(documentId , DocumentStatus.UPLOADED);

            log.info("Document uploaded successfully. ID: {}", documentId);

            return CompletableFuture.completedFuture(null);

        } catch (Exception ex) {

            log.error("Document upload failed. ID: {}", documentId, ex);

            return CompletableFuture.failedFuture(ex);
        }
    }

    public ResponseEntity<InputStreamResource> download(Long documentId) {

        DocumentData document = getDocument(documentId);

        if (!(document.getStatus() == DocumentStatus.UPLOADED || document.getStatus() == DocumentStatus.COMPLETED)) {
            throw new DocumentException(
                    "Document is not available for download",
                    HttpStatus.CONFLICT
            );
        }

        try {
        	
            DocumentStorageService storage
                    = storageFactory.getStorage(document.getStorageType());
            
            InputStream docStream = storage.load(document.getStorageKey());
            int uuidIndex = document.getFilename().lastIndexOf("_");

            String downloadedFileName = uuidIndex != -1
                    ? document.getFilename().substring(0, uuidIndex)
                    : document.getFilename();
            
            return ResponseEntity.ok()
			.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + downloadedFileName + "\"")
			.contentType(MediaType.APPLICATION_OCTET_STREAM).body(new InputStreamResource(docStream));
            

        } catch (Exception ex) {
            
        	log.error("Document download failed. ID: {}", documentId, ex);

            throw new DocumentException(
                    "Failed to download document",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    ex
            );
        }
    }

    @Async("documentUploadExecutor")
    public CompletableFuture<Void> delete(Long documentId) {

        DocumentData document = getDocument(documentId);

        try {
            DocumentStorageService storage
                    = storageFactory.getStorage(document.getStorageType());

            storage.delete(document.getStorageKey());

            documentRepository.delete(document);

            log.info("Document deleted successfully. ID: {}", documentId);

            return CompletableFuture.completedFuture(null);

        } catch (Exception ex) {
            log.error("Document deletion failed. ID: {}", documentId, ex);

            return CompletableFuture.failedFuture(ex);
        }
    }


    public boolean exists(Long documentId) {

        DocumentData document = getDocument(documentId);

        DocumentStorageService storage
                = storageFactory.getStorage(document.getStorageType());

        return storage.exists(document.getStorageKey());
    }


    private DocumentData getDocument(Long documentId) {

        return documentRepository.findById(documentId)
                .orElseThrow(() -> new DocumentException(
                        "Document not found: " + documentId,
                        HttpStatus.NOT_FOUND
                ));
    }


}
