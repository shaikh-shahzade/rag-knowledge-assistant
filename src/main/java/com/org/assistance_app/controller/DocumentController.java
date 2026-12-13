package com.org.assistance_app.controller;

import java.io.InputStream;
import java.util.List;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.org.assistance_app.entity.Department;
import com.org.assistance_app.entity.DocumentData;
import com.org.assistance_app.entity.User;
import com.org.assistance_app.service.DocumentService;

@RestController
@RequestMapping("document")
@CrossOrigin("*")
public class DocumentController {

	private DocumentService documentService;

	public DocumentController(DocumentService documentService) {
		this.documentService = documentService;
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE , value = "/{department}")
	public ResponseEntity<DocumentData> uploadDocument(@RequestParam("file") MultipartFile file , Authentication authentication , @PathVariable(name = "department") Department department) {

		User user =  (User) authentication.getPrincipal();
		DocumentData response = documentService.processDocument(file , user , department);

		return ResponseEntity.accepted().body(response);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping(value = "/{department}/files" ,  consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<List<DocumentData>> processMultipleDocument( @RequestParam("files") List<MultipartFile> files, Authentication authentication , @PathVariable(name = "department") Department department) {

		User user =  (User) authentication.getPrincipal();
		List<DocumentData> response = documentService.processMultipleDocument(files , user , department );

		return ResponseEntity.accepted().body(response);
	}

	@GetMapping
	public ResponseEntity<List<DocumentData>> getAllDocuments(Authentication authentication) {

		User user =  (User) authentication.getPrincipal();

		List<DocumentData> documents = documentService.getAllDocuments(user);

		return ResponseEntity.ok(documents);
	}

	@GetMapping("/{documentId}/download")
	public ResponseEntity<InputStreamResource> downloadDocument(@PathVariable Long documentId, Authentication authentication) {

		User user =  (User) authentication.getPrincipal();

		ResponseEntity<InputStreamResource> document = documentService.generateDownloadURL(documentId , user);
		return document; 
	}

	// Delete document and associated vectors and metadata
	@DeleteMapping("/{documentId}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> deleteDocument(@PathVariable Long documentId, Authentication authentication) {

		User user =  (User) authentication.getPrincipal();

		documentService.deleteDocument(documentId, user);

		return ResponseEntity.accepted().build();
	}

}
