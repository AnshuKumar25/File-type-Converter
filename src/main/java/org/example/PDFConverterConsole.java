package org.example;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.encryption.AccessPermission;
import org.apache.pdfbox.pdmodel.encryption.StandardProtectionPolicy;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Scanner;

public class PDFConverterConsole {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get Image Path
        System.out.print("Enter the image file path: ");
        String imagePath = scanner.nextLine();

        // Get DOC File Path
        System.out.print("Enter the DOC file path: ");
        String docPath = scanner.nextLine();

        // Get Text File Path
        System.out.print("Enter the text file path: ");
        String textPath = scanner.nextLine();

        // Get additional text input from user
        System.out.print("Enter the text you want to add to the PDF: ");
        String userText = scanner.nextLine();

        try {
            createPDF(imagePath, docPath, textPath, userText);
            System.out.println("PDF Created Successfully!");
        } catch (Exception ex) {
            System.err.println("Error: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }

    // Logic to Create PDF with Image, Text from DOC, Text File, and User Text
    private static void createPDF(String imagePath, String docPath, String textPath, String userText) throws Exception {
        PDDocument document = new PDDocument();
        try {
            // Add image to PDF if provided
            if (imagePath != null && !imagePath.isEmpty()) {
                PDPage imagePage = new PDPage();
                document.addPage(imagePage);
                BufferedImage bufferedImage = ImageIO.read(new File(imagePath));
                if (bufferedImage != null) {
                    PDImageXObject image = PDImageXObject.createFromFile(imagePath, document);
                    PDPageContentStream contentStream1 = new PDPageContentStream(document, imagePage);
                    contentStream1.drawImage(image, 100, 300, 400, 400);
                    contentStream1.close();
                } else {
                    throw new IOException("Unsupported image format or image not found: " + imagePath);
                }
            }
// Passkey Protection
            final int KeyLength = 128;



            AccessPermission accessPermission = new AccessPermission();
            StandardProtectionPolicy sp = new StandardProtectionPolicy("7777", "anshu", accessPermission);
            sp.setEncryptionKeyLength(KeyLength);
            sp.setPermissions(accessPermission);
            document.protect(sp);
            // Extract text from DOC and add to PDF
            if (docPath != null && !docPath.isEmpty()) {
                FileInputStream fis = new FileInputStream(docPath);
                XWPFDocument doc = new XWPFDocument(fis);
                PDPage textPage = new PDPage();
                document.addPage(textPage);
                PDPageContentStream contentStream2 = new PDPageContentStream(document, textPage);
                contentStream2.beginText();
                contentStream2.setFont(PDType1Font.HELVETICA, 12);
                float currentY = 750; // Start Y position
                contentStream2.newLineAtOffset(25, currentY);

                // Loop through paragraphs to extract text
                for (var paragraph : doc.getParagraphs()) {
                    String paragraphText = paragraph.getText();
                    if (paragraphText != null && !paragraphText.isEmpty()) {
                        currentY = wrapTextAndAddToContentStream(contentStream2, paragraphText, 500, currentY); // Set max width here
                    }
                }
                contentStream2.endText();
                contentStream2.close();
                fis.close();
            }

            // Extract text from text file and add to PDF
            if (textPath != null && !textPath.isEmpty()) {
                FileInputStream fis = new FileInputStream(textPath);
                BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
                PDPage textFilePage = new PDPage();
                document.addPage(textFilePage);
                PDPageContentStream contentStream3 = new PDPageContentStream(document, textFilePage);
                contentStream3.beginText();
                contentStream3.setFont(PDType1Font.HELVETICA, 12);
                float currentY = 750; // Start Y position
                contentStream3.newLineAtOffset(25, currentY);
                String line;

                // Read each line from the text file
                while ((line = reader.readLine()) != null) {
                    currentY = wrapTextAndAddToContentStream(contentStream3, line, 500, currentY); // Set max width here
                }
                contentStream3.endText();
                contentStream3.close();
                reader.close();
            }

            // Add user input text to PDF with wrapping
            if (userText != null && !userText.isEmpty()) {
                PDPage userTextPage = new PDPage();
                document.addPage(userTextPage);
                PDPageContentStream contentStream4 = new PDPageContentStream(document, userTextPage);
                contentStream4.beginText();
                contentStream4.setFont(PDType1Font.HELVETICA, 12);
                float currentY = 750; // Start Y position
                contentStream4.newLineAtOffset(25, currentY);
                currentY = wrapTextAndAddToContentStream(contentStream4, userText, 500, currentY); // Set max width here
                contentStream4.endText();
                contentStream4.close();
            }

            // Save PDF
            document.save("console output.pdf");

        } finally {
            document.close();
        }
    }

    // Method to wrap text and add to content stream
    private static float wrapTextAndAddToContentStream(PDPageContentStream contentStream, String text, float maxWidth, float currentY) throws IOException {
        String[] words = text.split(" ");
        StringBuilder line = new StringBuilder();
        float lineHeight = 15f; // Set line height

        for (String word : words) {
            // Check the width of the line with the new word
            String testLine = line + word + " ";
            float testWidth = PDType1Font.HELVETICA.getStringWidth(testLine) / 1000 * 12; // 12 is the font size

            if (testWidth > maxWidth) {
                // If the width exceeds, draw the current line and start a new one
                contentStream.showText(line.toString());
                currentY -= lineHeight; // Move down for the new line
                contentStream.newLineAtOffset(0, -lineHeight); // Move the content stream down
                line = new StringBuilder(word + " "); // Start new line with the current word
            } else {
                line.append(word).append(" "); // Add the word to the line
            }
        }

        // Draw any remaining text in the line
        if (line.length() > 0) {
            contentStream.showText(line.toString());
        }
        return currentY; // Return the new Y position
    }
}
