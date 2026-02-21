
package test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadAndWriteToExcel {

	public static void main(String[] args) {

		readFromExcel();
		writeInToExcel();

	}

	public static void writeInToExcel() {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet();

		try {

			String data[][] = { { "Name", "Age", "City" }, { "hari", "32", "Hyderabad" },
					{ "babu", "33", "Bhubaneswar" } };

			for (int i = 0; i < data.length; i++) {
				Row row = sheet.createRow(i);
				for (int j = 0; j < data[i].length; j++) {
					Cell cell = row.createCell(j);
					cell.setCellValue(data[i][j]);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		// Write the workbook to a file
		try (FileOutputStream fos = new FileOutputStream("output.xlsx")) {
			workbook.write(fos);
			System.out.println("Excel file written successfully!");
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {

				workbook.close(); // Close the workbook
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

	public static void readFromExcel() {

		try {
			FileInputStream fis = new FileInputStream("SampleAutomation.xls");
			Workbook workbook = WorkbookFactory.create(fis);
			// Sheet s=workbook.getSheet("Sheet1"); //pass the sheet Name
			Sheet sheet = workbook.getSheetAt(0); // Get the first sheet\
			int rows = sheet.getPhysicalNumberOfRows();
			int columns = sheet.getRow(0).getPhysicalNumberOfCells();
			System.out.println("Rows:" + rows + " Columns: " + columns);

			for (Row row : sheet) {
				for (Cell cell : row) {
					System.out.println(cell.toString()+"\t");
				}

			}

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
