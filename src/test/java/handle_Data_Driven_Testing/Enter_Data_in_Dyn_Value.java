package handle_Data_Driven_Testing;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Enter_Data_in_Dyn_Value {

	public static void main(String[] args) throws IOException {

		/*FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"//testData//DynData.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("DynoData");
		Scanner sc = new Scanner(System.in);
		System.out.println("No.of.Rows: ");
		int noOfRows = sc.nextInt();
		System.out.println("No.of.Column: ");
		int noOfColumn = sc.nextInt();
		for(int r=0; r<=noOfRows; r++) {
			XSSFRow row = sheet.createRow(r);
			for(int c=0; c<noOfColumn; c++) {
				XSSFCell cell = row.createCell(c);
				cell.setCellValue(sc.next());
			}
		}
		workbook.write(file);
		workbook.close();
		file.close();
		System.out.println("File Created");
		*/
		
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"//testData//sample.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("smaple");
		XSSFRow row = sheet.createRow(3);
		XSSFCell cell = row.createCell(4);
		cell.setCellValue("Thanks");
		workbook.write(file);
		workbook.close();
		file.close();
		System.out.println("File Created....");
	}

}
