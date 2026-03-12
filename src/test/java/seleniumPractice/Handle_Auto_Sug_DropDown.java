package seleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handle_Auto_Sug_DropDown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://vinothqaacademy.com/demo-site-keyboard-events/");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("search-box")).sendKeys("P");
		List<WebElement> Languages = driver.findElements(By.xpath("//div[@id='suggestion-box']//div"));
		Thread.sleep(5000);
		for(WebElement lang:Languages) {
			if(lang.getText().equalsIgnoreCase("Perl")) {
				Thread.sleep(2000);
				Actions act = new Actions(driver);
				//act.keyDown(lang, Keys.ARROW_DOWN).keyDown(Keys.ENTER).keyUp(Keys.ENTER).keyUp(lang, Keys.ARROW_DOWN).perform();
				act.keyDown(lang, Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
				break;	
			}
			
		}

	}

}
