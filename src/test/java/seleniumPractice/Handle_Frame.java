package seleniumPractice;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_Frame {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://letcode.in/frame");
		driver.manage().window().maximize();
		
		WebElement firstIframe = driver.findElement(By.id("firstFr"));
		driver.switchTo().frame(firstIframe);
		driver.findElement(By.name("fname")).sendKeys("Karthi");
		driver.findElement(By.name("lname")).sendKeys("raja");
		//driver.switchTo().defaultContent();//Entirely goes out
		
		WebElement innerFrame = driver.findElement(By.xpath("//iframe[@src='innerframe']"));
		driver.switchTo().frame(innerFrame);
		
		driver.findElement(By.name("email")).sendKeys("abc123@gmail.com");
		
		
		
		

	}

}
