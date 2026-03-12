package webDriver_Methods;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {
	
	/* get(Url)
	 * getTitle()
	 * getCurrentUrl()
	 * getPageSource()
	 * getWindowHandle()
	 * getWindowsHandle()
	 */
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/");
		driver. manage().window().maximize();
		
		System.out.println("Title of the page is: " + driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		//System.out.println(driver.getPageSource());
		System.out.println(driver.getWindowHandle());
		
		driver.findElement(By.name("q")).sendKeys("Selenim automation"+Keys.ENTER);
		
		Set<String> winIDs = driver.getWindowHandles();
		System.out.println(winIDs);
		
		
	}

}
