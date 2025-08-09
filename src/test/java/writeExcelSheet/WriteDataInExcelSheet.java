package writeExcelSheet;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDataInExcelSheet {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream fis=new FileInputStream("./data2.xlsx");
		Workbook wb=new XSSFWorkbook(fis);
		Sheet sheet1=wb.getSheetAt(0);
		
		int lastrow=sheet1.getLastRowNum();
		
		for(int i=0;i<=lastrow;i++) {
			Row row=sheet1.getRow(i);
			Cell cell=row.createCell(2);
			cell.setCellValue("Training_selenium");
			
		}
		
		FileOutputStream fos=new FileOutputStream("./data2.xlsx");
		wb.write(fos);
		fos.flush();

	}

}
