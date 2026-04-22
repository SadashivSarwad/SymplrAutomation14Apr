package utils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	private static Workbook workbook;
	private static Sheet sheet;

	public static String getCellData(String filePath, String sheetName, int rowNum, int colNum) {
		try {
			FileInputStream fis = new FileInputStream(filePath);
			workbook = new XSSFWorkbook(fis);
			sheet =  workbook.getSheet(sheetName);

			Row row = sheet.getRow(rowNum);
			Cell cell = row.getCell(colNum);

			return cell.toString();

		} catch (Exception e) {
			e.printStackTrace();
			return "";
		}
	}

}
