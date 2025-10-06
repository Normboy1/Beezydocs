package com.googledocs.ui;

import javax.swing.*;
import java.awt.*;

public class EditorFrame extends JFrame {
    private JTextArea textArea;
    private JMenuBar menuBar;
    
    public EditorFrame() {
        setTitle("Google Docs Clone");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        
        // Initialize components
        initComponents();
        
        // Set up layout
        setupLayout();
    }
    
    private void initComponents() {
        // Create text area with line wrapping
        textArea = new JTextArea();
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        
        // Add scroll pane for the text area
        JScrollPane scrollPane = new JScrollPane(textArea);
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        
        // Initialize menu bar
        menuBar = new MenuBar(this);
        setJMenuBar(menuBar);
    }
    
    private void setupLayout() {
        // Set layout manager
        setLayout(new BorderLayout());
        
        // Add some padding
        JPanel paddingPanel = new JPanel(new BorderLayout());
        paddingPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        paddingPanel.add(textArea, BorderLayout.CENTER);
        
        add(paddingPanel, BorderLayout.CENTER);
    }
    
    public JTextArea getTextArea() {
        return textArea;
    }
}
