package com.org.assistance_app.document;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.ai.vectorstore.filter.FilterExpressionBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.org.assistance_app.entity.DocumentData;
import com.org.assistance_app.entity.DocumentStatus;
import com.org.assistance_app.repository.DocumentRepository;
import com.org.assistance_app.service.DocumentExtractionService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DocumentProcessingServiceImpl {

	private final DocumentExtractionService extractionService;
	private final TokenTextSplitter textSplitter;
	private final VectorStore vectorStore;
	private final DocumentRepository documentRepository;

	public DocumentProcessingServiceImpl(DocumentExtractionService extractionService, TokenTextSplitter textSplitter,
			VectorStore vectorStore, DocumentRepository documentRepository) {

		this.extractionService = extractionService;
		this.textSplitter = textSplitter;
		this.vectorStore = vectorStore;
		this.documentRepository = documentRepository;
	}

	public DocumentData processDocument(MultipartFile file, DocumentData uploadedDocument) {

		String filename = uploadedDocument.getFilename();
		String extension = uploadedDocument.getFileType();
		Long documentId = uploadedDocument.getId();

		try {

			// Extract document content
			List<Document> extractedDocuments = extractionService.extract(file);

			if (extractedDocuments.isEmpty()) {
				throw new IllegalArgumentException("No content could be extracted");
			}

			// Attach document metadata
			extractedDocuments.forEach(document -> {
				document.getMetadata().put("documentId", documentId.toString());
				document.getMetadata().put("filename", filename);
				document.getMetadata().put("fileType", extension);
			});

			// Generate chunks
			List<Document> chunks = textSplitter.split(extractedDocuments);

			if (chunks.isEmpty()) {
				throw new IllegalArgumentException("Document contains no indexable content");
			}

			// Attach chunk metadata
			for (int i = 0; i < chunks.size(); i++) {

				Document chunk = chunks.get(i);

				chunk.getMetadata().put("documentId", documentId.toString());

				chunk.getMetadata().put("filename", filename);
				chunk.getMetadata().put("fileType", extension);
				chunk.getMetadata().put("chunkIndex", i);
				chunk.getMetadata().put("totalChunks", chunks.size());
			}

			// Generate embeddings and save to PGVector
			vectorStore.add(chunks);
			
			// Update document record
			uploadedDocument.setExtractedDocuments(extractedDocuments.size());

			uploadedDocument.setTotalChunks(chunks.size());
			uploadedDocument.setStatus(DocumentStatus.COMPLETED);

			uploadedDocument = documentRepository.save(uploadedDocument);

			return uploadedDocument;

		} catch (Exception exception) {

			uploadedDocument.setStatus(DocumentStatus.FAILED);
			uploadedDocument.setErrorMessage(truncateError(exception.getMessage()));

			documentRepository.save(uploadedDocument);
			log.error(exception.toString());
			throw new RuntimeException("Document ingestion failed for: " + filename, exception);
		}
	}

	private String truncateError(String message) {

		if (message == null) {
			return "Unknown processing error";
		}

		return message.length() > 2000 ? message.substring(0, 2000) : message;
	}
	

	public void deleteDocumentChunks(Long docId)
	{
		Filter.Expression filter =
                new FilterExpressionBuilder()
                        .eq("documentId", docId.toString())
                        .build();

        vectorStore.delete(filter);
	}
}
