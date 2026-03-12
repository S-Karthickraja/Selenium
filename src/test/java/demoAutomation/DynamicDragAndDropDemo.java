package demoAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class DynamicDragAndDropDemo {
	WebDriver driver;
	Actions act;
	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Dynamic.html");
		driver.manage().window().maximize();
	}
	@Test(priority=1)
	void angularTest() {
		WebElement dragAng = driver.findElement(By.id("angular"));
		WebElement dropArea = driver.findElement(By.xpath("//div[@class='col-xs-4 col-xs-offset-2']/div"));
		act = new Actions(driver);
		act.dragAndDrop(dragAng, dropArea).build().perform();
	}
	@Test(priority=2)
	void mongoDPTest() {
		WebElement dragAng = driver.findElement(By.id("mongo"));
		WebElement dropArea = driver.findElement(By.id("droparea"));
		act.clickAndHold(dragAng).moveToElement(dropArea).release(dropArea).build().perform();
		
	}
	
	@Test(priority=3)
	void seleniumTest() {
		WebElement dragAng = driver.findElement(By.id("node"));
		WebElement dropArea = driver.findElement(By.id("droparea"));
		act.clickAndHold(dragAng).moveToElement(dropArea).release(dropArea).build().perform();
	}
	
	@AfterClass
	void tearDown() {
		//driver.quit();
		
	}
	
	
	

}
