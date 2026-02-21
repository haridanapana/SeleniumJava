package test;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.IOException;

public class WriteToPDF {
    public static void main(String[] args) {
        // Create a new PDF document
        PDDocument document = new PDDocument();

        try {
            // Add a blank page to the document
            PDPage page = new PDPage();
            document.addPage(page);

            // Create a content stream to write to the page
            PDPageContentStream contentStream = new PDPageContentStream(document, page);

            // Begin writing text
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA, 12); // Set font and size
            contentStream.newLineAtOffset(100, 700); // Set the starting position
            contentStream.showText("Hello, this is a sample text written to a PDF file! Test123");
            contentStream.endText();

            // Close the content stream
            contentStream.close();

            // Save the document to a file
            document.save("output.pdf");
            System.out.println("PDF created successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                // Close the document
                document.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
