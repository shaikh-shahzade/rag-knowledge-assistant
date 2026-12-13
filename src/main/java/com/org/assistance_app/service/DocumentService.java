package com.org.assistance_app.service;

import java.io.InputStream;
import java.util.List;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.org.assistance_app.entity.Department;
import com.org.assistance_app.entity.DocumentData;
import com.org.assistance_app.entity.User;


public interface DocumentService {

    DocumentData processDocument(MultipartFile file, User user, Department department);
    
    List<DocumentData> processMultipleDocument(List<MultipartFile> file , User user, Department department);

    List<DocumentData> getAllDocuments(User user);

    void deleteDocument(Long documentId, User user);

    ResponseEntity<InputStreamResource> generateDownloadURL(Long documentId, User user);
    

}

