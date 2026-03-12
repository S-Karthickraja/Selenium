package seleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlePaginationTable {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://letcode.in/advancedtable");
		driver.manage().window().maximize();
		
		/*
		//Open-Cart
		driver.get("https://demo3x.opencartreports.com/admin/index.php");
		driver.findElement(By.id("input-username")).sendKeys("demo");
		driver.findElement(By.id("input-password")).sendKeys("demo");
		driver.findElement(By.xpath("//*[text()=' Login']")).click();
		
		driver.findElement(By.xpath("//li[@id='menu-customer']//a[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id='collapse5']//li[1]//a")).click();
		
		//Total Pages
		String text = driver.findElement(By.xpath("//div[contains(text(),'Showing')]")).getText();
		int totalPage =Integer.parseInt(text.substring(text.indexOf("(")+1, text.indexOf("Pages")-1));

		//Repating Pages
		for(int p = 1;p<=totalPage;p++) {
			if(p>1) {
				
			}
		}
		*/
		
		for(int p=1;p<=11;p++) {
			int rowSize = driver.findElements(By.xpath("//tr[@class='ng-star-inserted']")).size();
			for(int d=1; d<=rowSize;d++) {
				Thread.sleep(1000);
				String s_No = driver.findElement(By.xpath("//tr[@class='ng-star-inserted']["+d+"]//td[1]")).getText();
				System.out.println(s_No);
				String uni_Name = driver.findElement(By.xpath("//tr[@class='ng-star-inserted']["+d+"]//td[2]")).getText();
				System.out.println(uni_Name);
			}
			if(p>1) {
				WebElement active_Page = driver.findElement(By.xpath("//button[text()='›']"));
				active_Page.click();	
				}	
			
			
		}	
		
	}

}
