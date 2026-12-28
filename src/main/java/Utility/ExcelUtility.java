package Utility;


	import java.io.FileInputStream;

	import org.apache.poi.ss.usermodel.*;

	public class ExcelUtility {

	    public static Object[][] getExcelData(
	            String filePath, String sheetName) {

	        Object[][] data = null;

	        try (
	            FileInputStream fis = new FileInputStream(filePath);
	            Workbook workbook = WorkbookFactory.create(fis)
	        ) {

	            Sheet sheet = workbook.getSheet(sheetName);

	            if (sheet == null) {
	                throw new RuntimeException(
	                    "Sheet not found: " + sheetName
	                );
	            }

	            DataFormatter formatter = new DataFormatter();

	            int rowCount = sheet.getPhysicalNumberOfRows();

	            int colCount = sheet.getRow(0).getLastCellNum();

	            data = new Object[rowCount - 1][colCount];

	            for (int i = 1; i < rowCount; i++) {

	                Row row = sheet.getRow(i);

	                for (int j = 0; j < colCount; j++) {

	                    Cell cell = (row == null)
	                            ? null : row.getCell(j);

	                    if (cell != null) {

	                        data[i - 1][j] =
	                            formatter.formatCellValue(cell);

	                    } else {

	                        data[i - 1][j] = "";
	                    }
	                }
	            }

	        } catch (Exception e) {

	            throw new RuntimeException(
	                "Unable to read Excel file: " + filePath, e
	            );
	        }

	        return data;
	    }
	}



