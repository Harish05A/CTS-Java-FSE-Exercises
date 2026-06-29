package FactoryMethodPatternExample;

public class FactoryMethodTest {
    public static void main(String[] args) {
        System.out.println("=== Testing Factory Method Pattern ===");

        // Test Word Document Creation
        System.out.println("\n--- Testing Word Document Factory ---");
        DocumentFactory wordFactory = new WordDocumentFactory();
        Document wordDoc = wordFactory.createDocument();
        wordDoc.open();
        wordDoc.save();
        wordDoc.close();

        // Test PDF Document Creation
        System.out.println("\n--- Testing PDF Document Factory ---");
        DocumentFactory pdfFactory = new PdfDocumentFactory();
        Document pdfDoc = pdfFactory.createDocument();
        pdfDoc.open();
        pdfDoc.save();
        pdfDoc.close();

        // Test Excel Document Creation using the template method processDocument()
        System.out.println("\n--- Testing Excel Document Factory via helper ---");
        DocumentFactory excelFactory = new ExcelDocumentFactory();
        excelFactory.processDocument();
    }
}
