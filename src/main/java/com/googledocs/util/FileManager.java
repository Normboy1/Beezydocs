package com.googledocs.util;

import com.googledocs.model.Document;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;

public class FileManager {
    
    public static Document openDocument() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Open Document");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Text Files", "txt", "md", "html", "java"));
        
        int userSelection = fileChooser.showOpenDialog(null);
        
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToOpen = fileChooser.getSelectedFile();
            try {
                String content = new String(Files.readAllBytes(fileToOpen.toPath()), StandardCharsets.UTF_8);
                Document doc = new Document(fileToOpen.getName(), content);
                doc.setFile(fileToOpen);
                doc.setModified(false);
                return doc;
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null,
                    "Error opening file: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
        return null;
    }
    
    public static boolean saveDocument(Document document) {
        if (document.getFile() == null) {
            return saveDocumentAs(document);
        }
        
        try (FileWriter writer = new FileWriter(document.getFile())) {
            writer.write(document.getContent());
            document.setModified(false);
            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                "Error saving file: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    public static boolean saveDocumentAs(Document document) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Document As");
        fileChooser.setSelectedFile(new File(document.getTitle()));
        fileChooser.setFileFilter(new FileNameExtensionFilter("Text Files", "txt"));
        
        int userSelection = fileChooser.showSaveDialog(null);
        
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            // Ensure the file has a .txt extension
            if (!fileToSave.getName().contains(".")) {
                fileToSave = new File(fileToSave.getAbsolutePath() + ".txt");
            }
            
            try (FileWriter writer = new FileWriter(fileToSave)) {
                writer.write(document.getContent());
                document.setFile(fileToSave);
                document.setTitle(fileToSave.getName());
                document.setModified(false);
                return true;
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null,
                    "Error saving file: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
        return false;
    }
    
    public static void printDocument(String content) {
        try {
            // Simple print implementation
            // In a real application, you would use Java's printing API
            JTextArea textArea = new JTextArea(content);
            boolean complete = textArea.print();
            
            if (!complete) {
                JOptionPane.showMessageDialog(null,
                    "Printing was cancelled or failed",
                    "Print",
                    JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Error printing document: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
