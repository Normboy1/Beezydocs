package com.docclone.service;

import com.itextpdf.html2pdf.HtmlConverter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class PdfService {
    
    public byte[] generatePdfFromHtml(String title, String htmlContent) throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        
        // Create HTML document structure
        String fullHtml = createHtmlDocument(title, htmlContent);
        
        try {
            // Convert HTML to PDF
            HtmlConverter.convertToPdf(fullHtml, outputStream);
        } catch (Exception e) {
            // Fallback to simple text PDF if HTML conversion fails
            return generateSimplePdf(title, stripHtml(htmlContent));
        }
        
        return outputStream.toByteArray();
    }
    
    private String createHtmlDocument(String title, String htmlContent) {
        return "<!DOCTYPE html>" +
               "<html>" +
               "<head>" +
               "<meta charset='UTF-8'>" +
               "<title>" + escapeHtml(title) + "</title>" +
               "<style>" +
               "body { font-family: Arial, sans-serif; margin: 40px; line-height: 1.6; }" +
               "h1 { color: #333; border-bottom: 2px solid #333; padding-bottom: 10px; }" +
               "p { margin-bottom: 15px; }" +
               "</style>" +
               "</head>" +
               "<body>" +
               "<h1>" + escapeHtml(title) + "</h1>" +
               "<div>" + htmlContent + "</div>" +
               "</body>" +
               "</html>";
    }
    
    private byte[] generateSimplePdf(String title, String textContent) throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(outputStream);
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);
        
        // Add title
        document.add(new Paragraph(title)
                .setFontSize(18)
                .setBold());
        
        // Add content
        document.add(new Paragraph(textContent)
                .setFontSize(12));
        
        document.close();
        return outputStream.toByteArray();
    }
    
    private String stripHtml(String html) {
        if (html == null) return "";
        return html.replaceAll("<[^>]*>", "").trim();
    }
    
    private String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                  .replace("<", "&lt;")
                  .replace(">", "&gt;")
                  .replace("\"", "&quot;")
                  .replace("'", "&#39;");
    }
}
