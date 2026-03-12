package demoAutomation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HandleDynamicDropDownDemo {
	WebDriver driver;
	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
	}
	
	@Test
	void dropDown() {
		List<WebElement> options = driver.findElements(By.xpath("//*[@id='Skills']/option"));
		options.stream().filter(i-> i.getText().equalsIgnoreCase("End User Support")).findFirst().ifPresent(WebElement::click);
	}
	
	@AfterClass
	void tearDown() {
		
	}

}
