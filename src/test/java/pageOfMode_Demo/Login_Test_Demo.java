package pageOfMode_Demo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Login_Test_Demo {
	WebDriver driver;
	@BeforeClass
	void setUp() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	}
	
	@Test
	void LoginTest() {
		Using_PageFactory test = new Using_PageFactory(driver);
		test.setUserName("Admin");
		test.setPassword("admin123");
	}
	
	@AfterClass
	void tearDown() {
		driver.quit();
	}

}
