package com.org.assistance_app.controller;

import java.io.InputStream;
import java.util.List;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.org.assistance_app.entity.DocumentData;
import com.org.assistance_app.service.DocumentService;

@RestController
@RequestMapping("document")
@CrossOrigin("*")
public class DocumentController {

	private DocumentService documentService;

	public DocumentController(DocumentService documentService) {
		this.documentService = documentService;
	}

	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<DocumentData> uploadDocument(@RequestParam("file") MultipartFile file) {

		DocumentData response = documentService.processDocument(file);

		return ResponseEntity.accepted().body(response);
	}
	
	@PostMapping(value = "files" ,  consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<List<DocumentData>> processMultipleDocument( @RequestParam("files") List<MultipartFile> files) {

		List<DocumentData> response = documentService.processMultipleDocument(files);

		return ResponseEntity.accepted().body(response);
	}

	@GetMapping
	public ResponseEntity<List<DocumentData>> getAllDocuments() {

		List<DocumentData> documents = documentService.getAllDocuments();

		return ResponseEntity.ok(documents);
	}

	@GetMapping("/{documentId}/download")
	public ResponseEntity<InputStreamResource> downloadDocument(@PathVariable Long documentId) {

		ResponseEntity<InputStreamResource> document = documentService.generateDownloadURL(documentId);
		return document; 
	}

	// Delete document and associated vectors and metadata
	@DeleteMapping("/{documentId}")
	public ResponseEntity<Void> deleteDocument(@PathVariable Long documentId) {

		documentService.deleteDocument(documentId);

		return ResponseEntity.accepted().build();
	}

}
