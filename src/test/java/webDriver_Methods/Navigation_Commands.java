package webDriver_Methods;
 
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation_Commands {

	public static void main(String[] args) throws MalformedURLException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.get("https://testautomationpractice.blogspot.com/");
		
		//Approach 1 for URL
		//navidate().to("URL")
		/*driver.navigate().to("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		*/
		
		//Approach 2
		
		URL myUrl = new URL("https://testautomationpractice.blogspot.com/");
		driver.navigate().to(myUrl);
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Blog")).click();
		System.out.println(driver.getCurrentUrl());
		//navigate.back()
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		//navigate.forward()
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		//navigate.refresh()
		driver.navigate().refresh();
		
		

	}

}
