package com.docclone.service;

import com.docclone.dto.DocumentRequest;
import com.docclone.dto.DocumentResponse;
import com.docclone.model.Document;
import com.docclone.model.DocumentVersion;
import com.docclone.model.User;
import com.docclone.repository.DocumentRepository;
import com.docclone.repository.DocumentVersionRepository;
import com.docclone.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DocumentService {
    
    @Autowired
    private DocumentRepository documentRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private DocumentVersionRepository versionRepository;
    
    @Transactional
    public DocumentResponse createDocument(DocumentRequest request, String username) {
        User user = getOrCreateAnonymousUser();
        
        Document document = new Document();
        document.setTitle(request.getTitle());
        document.setContent(request.getContent() != null ? request.getContent() : "");
        document.setOwner(user);
        document.setPublic(true); // All documents are public now
        
        document = documentRepository.save(document);
        
        // Create initial version
        createVersion(document, user);
        
        return mapToResponse(document);
    }
    
    @Transactional
    public DocumentResponse updateDocument(Long id, DocumentRequest request, String username) {
        User user = getOrCreateAnonymousUser();
        
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));
        
        document.setTitle(request.getTitle());
        document.setContent(request.getContent());
        document.setPublic(true); // All documents are public
        
        document = documentRepository.save(document);
        
        // Create new version
        createVersion(document, user);
        
        return mapToResponse(document);
    }
    
    @Transactional
    public void updateDocumentContent(Long id, String content, String username) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));
        
        document.setContent(content);
        documentRepository.save(document);
    }
    
    public DocumentResponse getDocument(Long id, String username) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));
        
        return mapToResponse(document);
    }
    
    public List<DocumentResponse> getUserDocuments(String username) {
        return documentRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public void deleteDocument(Long id, String username) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));
        
        documentRepository.delete(document);
    }
    
    @Transactional
    public void addCollaborator(Long documentId, String collaboratorUsername, String ownerUsername) {
        // Simplified - no collaborators needed since all docs are public
        return;
    }
    
    private User getOrCreateAnonymousUser() {
        return userRepository.findByUsername("anonymous")
                .orElseGet(() -> {
                    User user = new User();
                    user.setUsername("anonymous");
                    user.setEmail("anonymous@example.com");
                    user.setPassword("password"); // Not used
                    return userRepository.save(user);
                });
    }
    
    private void createVersion(Document document, User user) {
        DocumentVersion lastVersion = versionRepository.findTopByDocumentOrderByVersionNumberDesc(document);
        int versionNumber = (lastVersion != null) ? lastVersion.getVersionNumber() + 1 : 1;
        
        DocumentVersion version = new DocumentVersion();
        version.setDocument(document);
        version.setContent(document.getContent());
        version.setUser(user);
        version.setVersionNumber(versionNumber);
        
        versionRepository.save(version);
    }
    
    private boolean hasAccess(Document document, User user) {
        return document.getOwner().getId().equals(user.getId()) ||
               document.getCollaborators().contains(user) ||
               document.isPublic();
    }
    
    private DocumentResponse mapToResponse(Document document) {
        return new DocumentResponse(
            document.getId(),
            document.getTitle(),
            document.getContent(),
            document.getOwner().getUsername(),
            document.getOwner().getId(),
            document.getCreatedAt(),
            document.getUpdatedAt(),
            document.isPublic()
        );
    }
}
