package fileinputstream;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataIntoExcel {

	public static void main(String[] args) throws Throwable {

		// open file in read mode
		FileInputStream fis = new FileInputStream("D:\\ExcelFile\\readData.xlsx");

		// goto particular file
		Workbook wb = WorkbookFactory.create(fis);

		// go to particular sheet
		Sheet sh = wb.getSheet("Sheet1");

		// go to particular row
		Row r = sh.getRow(5);

		// keep the cell ready for writing purpose
		Cell c = r.createCell(0);

		// provide Data
		c.setCellValue("Nitin Patil");

		// open file in write mode
		FileOutputStream fos = new FileOutputStream("D:\\ExcelFile\\readData.xlsx");

		// save the changes made in the file
		wb.write(fos);
		System.out.println("Done writing");

	}

}
