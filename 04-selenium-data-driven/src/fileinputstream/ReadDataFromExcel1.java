package fileinputstream;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel1 {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		FileInputStream fis = new FileInputStream("D:\\ExcelFile\\readData.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		
		System.out.println(wb.getSheet("sheet1").getRow(2).getCell(1).getNumericCellValue());

	}

}
