package com.docclone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DocumentUpdateMessage {
    private Long documentId;
    private String content;
    private String username;
    private String action; // "update", "cursor", "join", "leave"
    private Integer cursorPosition;
}
