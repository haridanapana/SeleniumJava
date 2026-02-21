package test;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

public class ReadFromCSVFile {

	public static void main(String[] args) throws CsvValidationException, IOException {

		try {
			CSVReader csvReader = new CSVReader(new FileReader("CommonUploadp2p.csv"));
			String line[];

			while ((line = csvReader.readNext()) != null) {
				for (String value : line) {
					System.out.print(value + "\t");
				}
				System.out.println();

			}

		} catch (FileNotFoundException e) {

		}

	}

}
