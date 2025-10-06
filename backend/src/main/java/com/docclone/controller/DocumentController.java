package com.docclone.controller;

import com.docclone.dto.DocumentRequest;
import com.docclone.dto.DocumentResponse;
import com.docclone.service.DocumentService;
import com.docclone.service.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "http://localhost:3000")
public class DocumentController {
    
    @Autowired
    private DocumentService documentService;
    
    @Autowired
    private PdfService pdfService;
    
    @PostMapping
    public ResponseEntity<?> createDocument(@RequestBody DocumentRequest request) {
        try {
            DocumentResponse response = documentService.createDocument(request, "anonymous");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @GetMapping
    public ResponseEntity<?> getUserDocuments() {
        try {
            List<DocumentResponse> documents = documentService.getUserDocuments("anonymous");
            return ResponseEntity.ok(documents);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getDocument(@PathVariable Long id) {
        try {
            DocumentResponse response = documentService.getDocument(id, "anonymous");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateDocument(@PathVariable Long id, @RequestBody DocumentRequest request) {
        try {
            DocumentResponse response = documentService.updateDocument(id, request, "anonymous");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDocument(@PathVariable Long id) {
        try {
            documentService.deleteDocument(id, "anonymous");
            return ResponseEntity.ok().body(Map.of("message", "Document deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @PostMapping("/{id}/collaborators")
    public ResponseEntity<?> addCollaborator(@PathVariable Long id, 
                                            @RequestBody Map<String, String> request) {
        try {
            documentService.addCollaborator(id, request.get("username"), "anonymous");
            return ResponseEntity.ok().body(Map.of("message", "Collaborator added successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @GetMapping("/{id}/download/pdf")
    public ResponseEntity<byte[]> downloadDocumentAsPdf(@PathVariable Long id) {
        try {
            DocumentResponse document = documentService.getDocument(id, "anonymous");
            
            // Generate PDF
            byte[] pdfBytes = pdfService.generatePdfFromHtml(document.getTitle(), document.getContent());
            
            // Create filename
            String filename = sanitizeFilename(document.getTitle()) + ".pdf";
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", filename);
            headers.setContentLength(pdfBytes.length);
            
            return ResponseEntity.ok()
                    .headers(headers)
                    .body(pdfBytes);
                    
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    private String sanitizeFilename(String filename) {
        if (filename == null || filename.trim().isEmpty()) {
            return "document";
        }
        // Remove invalid characters for filenames
        return filename.replaceAll("[^a-zA-Z0-9\\-_\\s]", "")
                      .replaceAll("\\s+", "_")
                      .substring(0, Math.min(filename.length(), 50));
    }
}
