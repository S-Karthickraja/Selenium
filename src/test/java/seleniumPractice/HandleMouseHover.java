package seleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandleMouseHover {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://webflow.com/made-in-webflow/mouse-hover");
		driver.manage().window().maximize();
		
		WebElement tarEle = driver.findElement(By.xpath("//div[@class='wf-1rzwxxs wf-1oke7um --styled-julvQX']"));
		Actions act = new Actions(driver);
		act.moveToElement(tarEle).click().build().perform();

	}

}
