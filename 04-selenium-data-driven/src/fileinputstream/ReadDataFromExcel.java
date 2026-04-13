package fileinputstream;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel {

	public static void main(String[] args) throws Throwable {
		//open file in read mode
		FileInputStream fis =new FileInputStream("D:\\ExcelFile\\readData.xlsx");
		//take control of that file
		Workbook wb = WorkbookFactory.create(fis);
		//Go to particular sheet
		Sheet sh = wb.getSheet("Sheet1"); 
		//Go to particular row
		Row r = sh.getRow(1);
		//Go to particular cell
		Cell c = r.getCell(0);
		
		//capture the string cell value
		String value = c.getStringCellValue();
		
		//print it
		System.out.println(value);

	}

}
