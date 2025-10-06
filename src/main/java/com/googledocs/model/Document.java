package com.googledocs.model;

import java.io.File;
import java.time.LocalDateTime;

public class Document {
    private String title;
    private String content;
    private File file;
    private LocalDateTime lastModified;
    private boolean isModified;

    public Document() {
        this.title = "Untitled Document";
        this.content = "";
        this.lastModified = LocalDateTime.now();
        this.isModified = false;
    }

    public Document(String title, String content) {
        this.title = title;
        this.content = content;
        this.lastModified = LocalDateTime.now();
        this.isModified = false;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        this.lastModified = LocalDateTime.now();
        this.isModified = true;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
        this.lastModified = LocalDateTime.now();
        this.isModified = true;
    }

    public File getFile() {
        return file;
    }

    public void setFile(File file) {
        this.file = file;
        if (file != null) {
            this.title = file.getName();
        }
    }

    public LocalDateTime getLastModified() {
        return lastModified;
    }

    public boolean isModified() {
        return isModified;
    }

    public void setModified(boolean modified) {
        isModified = modified;
    }

    public String getStatus() {
        return isModified ? "Modified" : "Saved";
    }
}
