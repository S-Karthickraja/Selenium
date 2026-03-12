package handle_Data_Driven_Testing;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Writing_Data_into_Excel {

	public static void main(String[] args) throws IOException {

		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"//testdata//myfile.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Data");
		XSSFRow row = sheet.createRow(0);
		row.createCell(0).setCellValue("Java");
		row.createCell(1).setCellValue("Selenium");
		row.createCell(2).setCellValue("Automation");
		XSSFRow row1 = sheet.createRow(1);
		row1.createCell(0).setCellValue("TypeScript");
		row1.createCell(1).setCellValue("PlayWright");
		row1.createCell(2).setCellValue("Automation");
		workbook.write(file);
		workbook.close();
		file.close();
		System.out.println("File Created...");
	}

}
