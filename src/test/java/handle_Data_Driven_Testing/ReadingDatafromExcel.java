package handle_Data_Driven_Testing;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingDatafromExcel {

	public static void main(String[] args) throws IOException {
		

		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testData\\IDE.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheet("Detail plan");
		int totalrows = sheet.getLastRowNum();
		int totalColumn = sheet.getRow(0).getLastCellNum();
		//In Excel Row count start from '0' but Cell or Column count start from '1'
		System.out.println("No of rows: "+totalrows); //7
		System.out.println("No of Cells: "+totalColumn);//6
		//According to java rows and cell count start from '0'
		for(int r=0; r<=totalrows; r++) { //0<=7
			XSSFRow currentRow = sheet.getRow(r);
			for(int c=0; c<totalColumn; c++) {//0<6
				XSSFCell cellValue = currentRow.getCell(c);
			    System.out.println(cellValue.toString()+"\t");
			}
		}
		workbook.close();
		file.close();
		
		

	}

}
