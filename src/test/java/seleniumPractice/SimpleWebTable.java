package seleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleWebTable {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://letcode.in/table");
		driver.manage().window().maximize();

		/*//1. Total number of rows and Columns in table
		List<WebElement> shoppingRows = driver.findElements(By.xpath("//table[@id='shopping']//tbody//tr"));
		int rows = shoppingRows.size();
		System.out.println("No.of.rows: "+rows);
		
		List<WebElement> shoppingCol = driver.findElements(By.xpath("//table[@id='shopping']//thead//tr//th"));
		int column = shoppingCol.size();
		System.out.println("No.of.Column:" + column);
		
		//2. Read data from specific rows and columns
		List<WebElement> data = driver.findElements(By.xpath("//table[@id='shopping']//tbody//tr[1]//td"));
		for(WebElement itemName:data) {
			System.out.println("Item name and price: "+ itemName.getText());
		}
		
		System.out.println("-------------------------------");
		
		//3. Read data from all the rows and Column
		
		//Read the header
		List<WebElement> headerRows = driver.findElements(By.xpath("//table[@id='shopping']//thead//tr"));
		int hrows = headerRows.size();
		System.out.println("No.of.rows: "+hrows);
		
		for(WebElement headerData:headerRows) {
			System.out.print(headerData.getText()+"\t");
		}
		System.out.println();
		
		for(int r=1; r<=rows; r++) {
			for(int c=1; c<=column; c++) {
				String itemsAndPrice= driver.findElement(By.xpath("//table[@id='shopping']//tbody//tr["+r+"]//td["+c+"]")).getText();
				System.out.print(itemsAndPrice + "\t");
			}
			System.out.println();
		}
		
		int total=0;
		for(int r=1;r<=rows;r++) {
			String num = driver.findElement(By.xpath("//table[@id='shopping']//tbody//tr["+r+"]//td[2]")).getText();
			total=total+Integer.parseInt(num);
		}
		System.out.println("Total Price is: "+total);
		
		*/
		
		//2. Mark Raj as Present
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id='simpletable']//tbody//tr"));
		int row = rows.size();
		System.out.println("No.of rows: "+row);
		
		List<WebElement> columns = driver.findElements(By.xpath("//table[@id='simpletable']//thead//tr//th"));
		int column = columns.size();
		System.out.println("No.of Colums: "+column);
		
		
		////table[@id='simpletable']//tbody//tr//td[2]
		/*for(int r=1;r<=row;r++) {
			String expected = driver.findElement(By.xpath("//table[@id='simpletable']//tbody//tr["+r+"]//td[2]")).getText();
			System.out.println(expected);
			if(expected.equals("Man")) {
				driver.findElement(By.xpath("//table[@id='simpletable']//tbody//tr["+r+"]//td[4]//input")).click();
				break;
			}
		}*/
		
		List<WebElement> data = driver.findElements(By.xpath("//table[@id='simpletable']//tbody//tr//td[2]"));
		for(WebElement lName:data) {
			 String name = lName.getText();
			Thread.sleep(1000);
			WebElement n1 = driver.findElement(By.xpath("//table[@id='simpletable']//tbody//tr//td["+name+"])"));
			
		
	}

}
	
}
