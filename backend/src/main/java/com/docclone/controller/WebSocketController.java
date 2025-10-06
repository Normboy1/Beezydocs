package com.docclone.controller;

import com.docclone.dto.DocumentUpdateMessage;
import com.docclone.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketController {
    
    @Autowired
    private DocumentService documentService;
    
    @MessageMapping("/document/{documentId}")
    @SendTo("/topic/document/{documentId}")
    public DocumentUpdateMessage handleDocumentUpdate(
            @DestinationVariable Long documentId,
            DocumentUpdateMessage message) {
        
        try {
            if ("update".equals(message.getAction())) {
                documentService.updateDocumentContent(documentId, message.getContent(), message.getUsername());
            }
            return message;
        } catch (Exception e) {
            message.setAction("error");
            return message;
        }
    }
}
