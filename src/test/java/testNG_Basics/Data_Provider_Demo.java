package testNG_Basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Data_Provider_Demo {
	
	WebDriver driver;
	
	@BeforeClass
	void setUp() {
		 
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	@Test(dataProvider="dp")
	void testLogin(String email, String pwd) throws InterruptedException {
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.id("input-email")).sendKeys(email);
		driver.findElement(By.id("input-password")).sendKeys(pwd);
		driver.findElement(By.xpath("//*[@value='Login']")).click();
		//Thread.sleep(2000);
		boolean status = driver.findElement(By.xpath("//*[@id='content']//h2[2]")).isDisplayed();
		if(status==true) {
			//Thread.sleep(1000);
			driver.findElement(By.xpath("//*[@class='list-group-item'][13]")).click();
			Assert.assertTrue(true);
		}
		else {
			Assert.fail();
		}
	}
	@AfterClass
	void tearDown() {
		driver.close();
	}
	
	//@DataProvider(name="dp", indices= {0,1})
	@DataProvider(name="dp")
	Object[][] loginData(){
		Object data[][] = {{"abc@gmail.com","abc@123"}, {"testingpractice270401@gmail.com","Testingpractice"},
				{"xyz@gmail.com","xyz@123"}};
		return data;
	}

}
