package org.example;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

public class PDFConverterGUI extends JFrame {
    private JTextField imageField, docField, txtFileField;
    private JTextArea textArea;

    public PDFConverterGUI() {
        setTitle("PDF Converter");  // Set JFrame name
        setSize(600, 600);  // Set JFrame size
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);  // Center the JFrame
        setLayout(new BorderLayout());

        // Background Image Setup
        JPanel bgPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                ImageIcon bgImage = new ImageIcon("bg.jpg"); // Path to your image
                g.drawImage(bgImage.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        bgPanel.setLayout(null);  // Using null layout for custom placement

        // Image File Input
        JLabel imageLabel = new JLabel("Image File:");
        imageLabel.setBounds(20, 20, 100, 25);
        bgPanel.add(imageLabel);

        imageField = new JTextField();
        imageField.setBounds(120, 20, 250, 25);
        bgPanel.add(imageField);

        JButton imageButton = new JButton("Browse");
        imageButton.setBounds(380, 20, 80, 25);
        imageButton.addActionListener(e -> chooseFile(imageField));
        bgPanel.add(imageButton);

        // Cross Button to Clear Image Path
        JButton clearImageButton = new JButton("X");
        clearImageButton.setBounds(470, 20, 45, 25);
        clearImageButton.addActionListener(e -> imageField.setText(""));
        bgPanel.add(clearImageButton);

        // DOC File Input
        JLabel docLabel = new JLabel("DOC File:");
        docLabel.setBounds(20, 60, 100, 25);
        bgPanel.add(docLabel);

        docField = new JTextField();
        docField.setBounds(120, 60, 250, 25);
        bgPanel.add(docField);

        JButton docButton = new JButton("Browse");
        docButton.setBounds(380, 60, 80, 25);
        docButton.addActionListener(e -> chooseFile(docField));
        bgPanel.add(docButton);

        // Cross Button to Clear DOC Path
        JButton clearDocButton = new JButton("X");
        clearDocButton.setBounds(470, 60, 45, 25);
        clearDocButton.addActionListener(e -> docField.setText(""));
        bgPanel.add(clearDocButton);

        // Text File Input
        JLabel txtFileLabel = new JLabel("Text File:");
        txtFileLabel.setBounds(20, 100, 100, 25);
        bgPanel.add(txtFileLabel);

        txtFileField = new JTextField();
        txtFileField.setBounds(120, 100, 250, 25);
        bgPanel.add(txtFileField);

        JButton txtFileButton = new JButton("Browse");
        txtFileButton.setBounds(380, 100, 80, 25);
        txtFileButton.addActionListener(e -> chooseFile(txtFileField));
        bgPanel.add(txtFileButton);

        // Cross Button to Clear Text File Path
        JButton clearTxtFileButton = new JButton("X");
        clearTxtFileButton.setBounds(470, 100, 45, 25);
        clearTxtFileButton.addActionListener(e -> txtFileField.setText(""));
        bgPanel.add(clearTxtFileButton);

        // Text Area Input
        JLabel textLabel = new JLabel("Text:");
        textLabel.setBounds(20, 140, 100, 25);
        bgPanel.add(textLabel);

        textArea = new JTextArea();
        textArea.setBounds(120, 140, 250, 100);
        bgPanel.add(textArea);

        // Cross Button to Clear Text Area
        JButton clearTextButton = new JButton("X");
        clearTextButton.setBounds(380, 140, 45, 25);
        clearTextButton.addActionListener(e -> textArea.setText(""));
        bgPanel.add(clearTextButton);

        // Add Convert Button
        JButton convertButton = new JButton("Convert");
        convertButton.setBounds(250, 300, 120, 30);
        convertButton.addActionListener(e -> {
            try {
                String imagePath = imageField.getText();
                String docPath = docField.getText();
                String textContent = textArea.getText();
                String txtFilePath = txtFileField.getText();
                createPDF(imagePath, docPath, txtFilePath, textContent);
                JOptionPane.showMessageDialog(null, "PDF Created Successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });
        bgPanel.add(convertButton);

        // Add the background panel to JFrame
        add(bgPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    // Method to open file chooser and get the selected file path
    private void chooseFile(JTextField textField) {
        JFileChooser fileChooser = new JFileChooser();
        int returnValue = fileChooser.showOpenDialog(null);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            textField.setText(selectedFile.getAbsolutePath());
        }
    }

    // Logic to create PDF with Image, DOC, and User Text
    private void createPDF(String imagePath, String docPath, String txtFilePath, String userText) throws Exception {
        PDDocument document = new PDDocument();
        try {
            // Add Image to PDF
            if (imagePath != null && !imagePath.isEmpty()) {
                PDPage imagePage = new PDPage();
                document.addPage(imagePage);
                PDImageXObject image = PDImageXObject.createFromFile(imagePath, document);
                PDPageContentStream contentStream = new PDPageContentStream(document, imagePage);
                contentStream.drawImage(image, 100, 300, 400, 400);
                contentStream.close();
            }

            // Extract Text from DOC and Add to PDF
            if (docPath != null && !docPath.isEmpty()) {
                FileInputStream fis = new FileInputStream(docPath);
                XWPFDocument doc = new XWPFDocument(fis);
                PDPage docPage = new PDPage();
                document.addPage(docPage);
                PDPageContentStream contentStream = new PDPageContentStream(document, docPage);
                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                contentStream.setLeading(14.5f);
                contentStream.newLineAtOffset(25, 700);
                doc.getParagraphs().forEach(paragraph -> {
                    try {
                        contentStream.showText(paragraph.getText());
                        contentStream.newLine();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
                contentStream.endText();
                contentStream.close();
            }

            // Add text from text file (if provided)
            if (txtFilePath != null && !txtFilePath.isEmpty()) {
                File txtFile = new File(txtFilePath);
                if (txtFile.exists()) {
                    PDPage txtFilePage = new PDPage();
                    document.addPage(txtFilePage);
                    PDPageContentStream contentStream = new PDPageContentStream(document, txtFilePage);
                    contentStream.beginText();
                    contentStream.setFont(PDType1Font.HELVETICA, 12);
                    contentStream.setLeading(14.5f);
                    contentStream.newLineAtOffset(25, 700);
                    contentStream.showText(new String(java.nio.file.Files.readAllBytes(txtFile.toPath())));
                    contentStream.endText();
                    contentStream.close();
                }
            }

            // Add User Input Text
            if (userText != null && !userText.isEmpty()) {
                PDPage textPage = new PDPage();
                document.addPage(textPage);
                PDPageContentStream contentStream = new PDPageContentStream(document, textPage);
                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                contentStream.setLeading(14.5f);
                contentStream.newLineAtOffset(25, 700);
                contentStream.showText(userText);
                contentStream.endText();
                contentStream.close();
            }

            // Save the PDF
            document.save("gui_output.pdf");
        } finally {
            document.close();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PDFConverterGUI::new);
    }
}


