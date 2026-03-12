package testNG_Basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

//Url: https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
public class Parallel_Test_Demo {
	WebDriver driver;
	@BeforeClass
	@Parameters({"browser","url"})
	void setUp(String br, String URL) {
		switch(br.toLowerCase()) {
			case "chrome": driver = new ChromeDriver(); break;
			case "edge": driver = new EdgeDriver(); break;
			default: System.out.println("Invalid browser");
			return;
		}
		//driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.manage().window().maximize();
	}
	@Test(priority=1, dataProvider="OrangeCre")
	void testLogin(String name, String pwd) throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@name='username']")).sendKeys(name);
		driver.findElement(By.xpath("//*[@name='password']")).sendKeys(pwd+Keys.ENTER);
	}
	@Test(priority=2)
	void testLogo() throws InterruptedException {
		Thread.sleep(5000);
		boolean status = driver.findElement(By.xpath("//*[text()='My Actions']")).isDisplayed();
		Assert.assertEquals(status, true,"WebElement is not present");
	}
	@Test(priority=3)
	void testTitle() throws InterruptedException {
		Thread.sleep(2000);
		Assert.assertEquals(driver.getTitle(),"OrangeHRM", "Title is not matching");
	}
	@Test(priority=4)
	void testURL() throws InterruptedException {
		Thread.sleep(2000);
		Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index", "Not Matching..");
	}
	@AfterClass
	void tearDown() {
		driver.close();
	}
	@DataProvider(name="OrangeCre")
	Object[][] loginData() {
		Object[][] data = {{"Admin", "admin123"}};
		return data;
	}
	
}
