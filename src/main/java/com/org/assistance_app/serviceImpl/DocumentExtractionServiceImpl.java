package com.org.assistance_app.serviceImpl;

import java.util.List;
import java.util.Locale;

import org.springframework.ai.document.Document;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.org.assistance_app.document.DocumentExtractorFactory;
import com.org.assistance_app.exception.DocumentException;
import com.org.assistance_app.service.DocumentExtractionService;
import com.org.assistance_app.service.DocumentExtractor;

@Service
public class DocumentExtractionServiceImpl implements DocumentExtractionService {

    private final DocumentExtractorFactory extractorFactory;

    public DocumentExtractionServiceImpl (DocumentExtractorFactory extractorFactory)
    {
        this.extractorFactory = extractorFactory;
    }

    public List<Document> extract(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Uploaded file is empty");
        }

        String filename = file.getOriginalFilename();

        if (filename == null || filename.isBlank()) {
            throw new IllegalArgumentException("Filename is missing");
        }

        String extension = getFileExtension(filename);

        try {

            DocumentExtractor extractor =
                extractorFactory.getExtractor(file.getContentType());

            List<Document> documents = extractor.extract(file);

            if (documents == null || documents.isEmpty()) {
                throw new IllegalArgumentException(
                        "No content could be extracted from the file");
            }

            // Add common metadata to every extracted document.
            documents.forEach(document -> {
                document.getMetadata().put("filename", filename);
                document.getMetadata().put("fileType", extension);
            });

            return documents.stream()
                    .filter(document -> document.getText() != null)
                    .filter(document -> !document.getText().isBlank())
                    .toList();

        } catch (Exception exception) {
            throw new DocumentException(
                    "Document extraction failed for: " + filename,
                    HttpStatus.NOT_ACCEPTABLE);
        }
    }


    private String getFileExtension(String filename) {

        int lastDotIndex = filename.lastIndexOf('.');

        if (lastDotIndex == -1 || lastDotIndex == filename.length() - 1) {
            throw new IllegalArgumentException(
                    "File must have a valid extension");
        }

        return filename.substring(lastDotIndex + 1)
                .toLowerCase(Locale.ROOT);
    }
}
