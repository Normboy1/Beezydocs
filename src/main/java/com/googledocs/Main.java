package com.googledocs;

import com.formdev.flatlaf.FlatLightLaf;
import com.googledocs.ui.EditorFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Set up FlatLaf for modern look and feel
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Failed to initialize LaF");
        }

        // Enable anti-aliasing for better text rendering
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        // Run the application
        SwingUtilities.invokeLater(() -> {
            EditorFrame frame = new EditorFrame();
            frame.setVisible(true);
        });
    }
}
