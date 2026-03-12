package seleniumPractice;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_Chrome_Options {
	
	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		//options.addArguments("--headless=new");
		//options.setAcceptInsecureCerts(true);
		//options.addArguments("start-maximized");
	    //options.addArguments("--disable-infobars");
	    //options.addArguments("--disable-notifications");
	    //options.addArguments("--incognito");
		options.addArguments("--window-size=1920,1800");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
	}

}
