package demoAutomation;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HandleWindowsDemo {
	WebDriver driver;

	@BeforeClass
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Windows.html");
		driver.manage().window().maximize();
	}

	@Test(priority=1)
	void newTappedWindows() {

		driver.findElement(By.xpath("//button[text()='    click   ']")).click();
		Set<String> windowsID = driver.getWindowHandles();
		List<String> windowList = new ArrayList<>(windowsID);
		String praentID = windowList.get(0);
		String childID = windowList.get(1);
		driver.switchTo().window(childID);
		System.out.println(driver.getTitle());//selenium
		driver.switchTo().window(childID).close();
		driver.switchTo().window(praentID);
		System.out.println(driver.getTitle());//Frames & windows
	}

	@Test(priority=2)
	void newSeparateWindow() {
		driver.findElement(By.xpath("//a[text()='Open New Seperate Windows']")).click();
		String parent = driver.getWindowHandle();
		driver.findElement(By.xpath("//button[text()='click']")).click();
		Set<String> windowsID = driver.getWindowHandles();
		for (String winIDS : windowsID) {
			String title = driver.switchTo().window(winIDS).getTitle();
			if (title.equalsIgnoreCase("Selenium")) {
				System.out.println(driver.getCurrentUrl());//https://www.selenium.dev/
				driver.switchTo().window(winIDS).close();
				driver.switchTo().window(parent);
			}
		}
	}

	@Test(priority=3)
	void separateMultiWindows() throws InterruptedException {
		driver.findElement(By.xpath("//a[text()='Open Seperate Multiple Windows']")).click();
		driver.findElement(By.xpath("//button[text()='click ']")).click();
		Set<String> windowIDs = driver.getWindowHandles();
		List<String> windowList = new ArrayList<>(windowIDs);
		String parentWindow = windowList.get(0);
		String childWindow = windowList.get(1);
		String grandChildWindow = windowList.get(2);
		String titleOfChild = driver.switchTo().window(childWindow).getTitle();//Index
		System.out.println(titleOfChild);
		String titleOfgrandChild = driver.switchTo().window(grandChildWindow).getTitle();//Selenium
		System.out.println(titleOfgrandChild);
		String titleOfparent = driver.switchTo().window(parentWindow).getTitle();//Frames & windows
		System.out.println(titleOfparent);

	}

	@AfterClass
	void tearDown() {
		//driver.quit();

	}

}
