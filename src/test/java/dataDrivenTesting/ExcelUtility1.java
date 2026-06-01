package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility1 {

	String testDataPath;  //"./testData/addProject.xlsx"
	
	public ExcelUtility1(String testDataPath) {
		super();
		this.testDataPath = testDataPath;
	}

	public String getDataFromExcel(String sheet , int row , int cell) throws Throwable {
		
		FileInputStream fis = new FileInputStream(testDataPath);
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheet).getRow(row).getCell(cell).toString();
		
		return data;
	}
	
	public int getRowCount(String sheet) throws Throwable {
		FileInputStream fis = new FileInputStream(testDataPath);
		Workbook wb = WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheet).getLastRowNum();
		
		return rowCount;
	}
	
	public void writeDataToExcel(String sheet , int row , int cell) throws Throwable {
		FileInputStream fis = new FileInputStream(testDataPath);
		Workbook wb = WorkbookFactory.create(fis);
		String value = null;
		wb.getSheet(sheet).getRow(row).createCell(cell).setCellValue(value);
	}
}
