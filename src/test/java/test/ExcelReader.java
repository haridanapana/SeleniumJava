package test;


	import org.apache.poi.ss.usermodel.*;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	import java.io.File;
	import java.io.FileInputStream;
	import java.io.IOException;

	public class ExcelReader {
	    public static void main(String[] args) {
	        // Path to the Excel file
	        String excelFilePath = "C:/Users/haribabu.d/Downloads/SampleAutomation.xls";

	        try (FileInputStream fis = new FileInputStream(new File(excelFilePath));
	             Workbook workbook = WorkbookFactory.create(fis)) {

	            // Get the first sheet
	            Sheet sheet = workbook.getSheetAt(0);

	            // Iterate through rows and cells
	            for (Row row : sheet) {
	                for (Cell cell : row) {
	                    // Get cell value based on its type
//	                    switch (cell.getCellType()) {
//	                        case STRING:
//	                            System.out.print(cell.getStringCellValue() + "\t");
//	                            break;
//	                        case NUMERIC:
//	                            System.out.print(cell.getNumericCellValue() + "\t");
//	                            break;
//	                        case BOOLEAN:
//	                            System.out.print(cell.getBooleanCellValue() + "\t");
//	                            break;
//	                        default:
//	                            System.out.print("UNKNOWN\t");
//	                            break;
	                	System.out.println(cell.toString());
	                    }
	                }
	                System.out.println(); // Move to the next line after each row
	            

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}


