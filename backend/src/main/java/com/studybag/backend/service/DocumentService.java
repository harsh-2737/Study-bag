
package com.studybag.backend.service;

import com.studybag.backend.entity.Document;
import com.studybag.backend.repository.DocumentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final DocumentStorageService documentStorageService;

    public DocumentService(
            DocumentRepository documentRepository,
            DocumentStorageService documentStorageService) {
        this.documentRepository = documentRepository;
        this.documentStorageService = documentStorageService;
    }

    public Document uploadDocument(MultipartFile file) throws IOException {

        String fileKey = documentStorageService.uploadFile(file);

        Document document = new Document();
        document.setFileName(file.getOriginalFilename());
        document.setFilePath(fileKey);
        document.setFileType(file.getContentType());
        document.setUploadDate(LocalDateTime.now());

        return documentRepository.save(document);
    }

    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

    public Optional<Document> getDocumentById(Integer id) {
        return documentRepository.findById(id);
    }

    public void deleteDocument(Integer id) {

        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        documentStorageService.deleteFile(document.getFilePath());
        documentRepository.delete(document);
    }
}
