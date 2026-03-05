  package utils;

	import java.io.FileInputStream;
	import java.io.IOException;

	import org.apache.poi.ss.usermodel.*;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	public class ExcelUtil {

	    static Workbook book;
	    static Sheet sheet;

	    // Excel Path
	    public static String TESTDATA_PATH =
	            System.getProperty("user.dir")
	            + "/src/main/resources/testdata/LoginData.xlsx";

	    // Read Data Method
	    public static Object[][] getTestData(String sheetName) {

	        FileInputStream file = null;
	        try {
	            file = new FileInputStream(TESTDATA_PATH);
	            book = new XSSFWorkbook(file);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        sheet = book.getSheet(sheetName);

	        int totalRows = sheet.getLastRowNum();
	        int totalCols = sheet.getRow(0).getLastCellNum();

	        Object[][] data = new Object[totalRows][totalCols];

	        // start from row 1 (skip header)
	        for (int i = 0; i < totalRows; i++) {

	            for (int j = 0; j < totalCols; j++) {

	                data[i][j] =
	                        sheet.getRow(i + 1)
	                             .getCell(j)
	                             .toString();
	            }
	        }

	        return data;
	    }
	}

