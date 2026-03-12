package seleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleUplaodFiles {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1. Scroll to Upload title
		WebElement title = driver.findElement(By.xpath("//*[text()='Upload Files']"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", title);
		
		//2. Upload single file
		//driver.findElement(By.id("singleFileInput")).sendKeys("C:\\Users\\2141602\\Downloads\\sql+server.pdf");
		
		//3. Upload Multiple file
		String file1 = "C:\\Users\\2141602\\Downloads\\sql+server.pdf";
		String file2 = "C:\\Users\\2141602\\Downloads\\sql server.docx";
		//String files = file1+"\n"+file2;
		driver.findElement(By.id("multipleFilesInput")).sendKeys(file1+"\n"+file2);
		
		

	}

}
