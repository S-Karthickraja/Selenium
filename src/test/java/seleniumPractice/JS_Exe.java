package seleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class JS_Exe {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		//ChromeDriver driver = new ChromeDriver();
		//JavascriptExecutor js = driver;
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1. Alternative of sendKeys()
		WebElement inputBox = driver.findElement(By.id("name"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','Aravinth')", inputBox);
		
		//2. Alternative of Click()
		WebElement radioBtn = driver.findElement(By.id("male"));
		js.executeScript("arguments[0].click()",radioBtn);
		
	}

}
