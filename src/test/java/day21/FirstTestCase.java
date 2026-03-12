package day21;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.WebDriver;


/*
 * TestCase:
 * 1. Launch browser (Chrome)
 * 2. Open URL https://demo.opencart.com/
 * 3. Validate title should be "Your Store"
 * 4. Close browser
 */

public class FirstTestCase {

	public static void main(String[] args) throws InterruptedException {
		
		//1. Launch browser (Chrome)
		//ChromeDriver driver = new ChromeDriver();
		WebDriver driver = new ChromeDriver();
		
		//waiting for 10 seconds
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		
		//2. Open URL https://demo.automationtesting.in/Register.html
		driver.get("https://demo.automationtesting.in/Register.html");

		//3. Validate title should be "Register"
		String act_title = driver.getTitle();
		if(act_title.equals("Register")) {
			System.out.println("Test Passes");
		}
		else {
			System.out.println("Test Failed");
		}
		
		//4. Close browser
		driver.close();
		
		

	}

}
