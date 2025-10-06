package com.docclone.dto;

import lombok.Data;

@Data
public class DocumentRequest {
    private String title;
    private String content;
    private boolean isPublic;
}
