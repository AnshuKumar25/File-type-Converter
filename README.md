# File Type Converter (PDF Generator using Apache PDFBox)

## 📌 Project Overview

The **File Type Converter** is a Java-based application that allows users to generate and manipulate **PDF documents programmatically**. The system uses the **Apache PDFBox library** to create PDF files, add text and images, and apply security features like encryption.

A **Graphical User Interface (GUI)** is implemented to make the tool user-friendly. Through the interface, users can provide input text, select images, and generate a formatted PDF document easily.

This project demonstrates how developers can build **document processing tools** using Java and open-source libraries.

---

# 🎯 Objectives

* Create PDF files programmatically.
* Add **text and images** to PDF documents.
* Combine multiple elements in a single PDF.
* Secure PDF files using **encryption**.
* Provide a **user-friendly GUI interface** for interacting with the application.

---

# 🛠 Technology Stack

## Programming Language

* **Java**

## Libraries and Tools

* **Apache PDFBox** – Used for creating and manipulating PDF files.
* **Java Swing / JavaFX** – Used for building the graphical user interface.

---

# 📄 Features

## 1️⃣ Create PDF Files

The system allows users to generate a new PDF file from scratch.

Capabilities include:

* Creating blank PDF documents
* Saving files to a selected directory
* Automatically formatting the output document

---

## 2️⃣ Add Text to PDF

Users can insert custom text into the generated PDF.

### Functionality

* Accepts text input from the GUI
* Places text inside the PDF document
* Supports formatted text placement

Example usage:

* Creating reports
* Adding descriptions
* Writing document content

---

## 3️⃣ Add Images to PDF

The application allows inserting images into the PDF file.

### Process

1. User selects an image file.
2. The image is embedded inside the PDF.
3. The image position and size are adjusted.

This feature is useful for:

* Adding logos
* Including diagrams
* Embedding screenshots

---

## 4️⃣ Combine Text and Images

The system supports **adding both text and images in the same document**.

Example layout:

* Title text at the top
* Image in the middle
* Description text below

This enables creation of **professional-looking documents**.

---

## 5️⃣ Secure PDF Using Encryption

The generated PDF files can be protected using encryption.

Security features include:

* Password protection
* Restricting editing
* Preventing unauthorized access

This helps maintain **document confidentiality and security**.

---

# 🖥 Graphical User Interface (GUI)

To improve usability, a **GUI interface** is developed.

### GUI Capabilities

* Enter text for the PDF document
* Select image files from the system
* Specify output file path
* Generate PDF with a single click

### Benefits

* Easy for non-technical users
* Interactive workflow
* No command-line usage required

---

# ⚙️ Working of the System

### Step 1: User Input

The user provides:

* Text content
* Image file (optional)
* Output file path

### Step 2: Processing

The Java application processes the input using **Apache PDFBox**.

### Step 3: PDF Generation

The system:

* Creates a new PDF document
* Adds text content
* Embeds selected images
* Applies encryption if enabled

### Step 4: Output

The generated PDF file is saved to the specified location.

---

# 📂 Project Structure

```id="9tq6ya"
file-type-converter/
│
├── src/
│   ├── Main.java
│   ├── PDFGenerator.java
│   ├── ImageHandler.java
│   └── EncryptionUtil.java
│
├── gui/
│   └── PDFGeneratorGUI.java
│
├── lib/
│   └── pdfbox.jar
│
└── README.md
```

---

# 🚀 How to Run the Project

## 1️⃣ Clone the Repository

```bash id="x6oxli"
git clone https://github.com/AnshuKumar25/file-type-converter.git
```

---

## 2️⃣ Add Apache PDFBox Library

Download PDFBox from:

https://pdfbox.apache.org/

Add the JAR file to your Java project libraries.

---

## 3️⃣ Compile the Program

```bash id="qnp5gm"
javac Main.java
```

---

## 4️⃣ Run the Application

```bash id="1rrz3b"
java Main
```

The GUI window will open for generating PDF files.

---

# 📚 Concepts Demonstrated

* Java Programming
* File Handling
* PDF Manipulation
* GUI Development
* Encryption and Security
* Document Processing

---

# 🔮 Future Enhancements

* Support for **multiple file type conversions**
* Drag-and-drop file interface
* Batch PDF generation
* Cloud storage integration
* Advanced PDF editing features

---

# 👨‍💻 Author

**Anshu Kumar**

Computer Engineering Student

---

# 📜 License

This project is created for **educational and learning purposes**.
