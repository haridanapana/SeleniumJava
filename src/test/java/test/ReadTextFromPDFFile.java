package test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

public class ReadTextFromPDFFile {

	public static void main(String[] args) {

		try {
			// File file = new File("example.pdf");
			PDDocument document = PDDocument.load(new File("example.pdf"));
			PDFTextStripper stripper = new PDFTextStripper();

			String text = stripper.getText(document);
			System.out.println(text);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
