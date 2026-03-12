package seleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandleShadowElement {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://selectorshub.com/xpath-practice-page/");
		driver.manage().window().maximize();
		
		/*driver.get("https://letcode.in/shadow");
		SearchContext shadow0 = driver.findElement(By.cssSelector("#open-shadow")).getShadowRoot();
		Thread.sleep(1000);
		WebElement fname = shadow0.findElement(By.cssSelector("#fname"));
		fname.sendKeys("Karthick");
		Actions act = new Actions(driver);
		act.moveToElement(fname).sendKeys(Keys.TAB).sendKeys("raja").build().perform();
		act.moveToElement(fname).sendKeys(Keys.TAB).sendKeys("Saravanan").perform();
		
		//document.querySelector("#open-shadow").shadowRoot.querySelector("#fname")
		
		SearchContext shadow0 = driver.findElement(By.cssSelector("#userName")).getShadowRoot();
		Thread.sleep(5000);
		SearchContext shadow1 = shadow0.findElement(By.cssSelector("#app2")).getShadowRoot();
		Thread.sleep(5000);		
		WebElement name = shadow1.findElement(By.cssSelector("#pizza"));
		name.sendKeys("Pizza");
		*/
		WebElement ele = driver.findElement(By.className("elementor-widget-container"));
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();",ele);
		WebElement sha0 = (WebElement)js.executeScript("document.querySelector('#userName').shadowRoot.querySelector('#app2').shadowRoot.querySelector('input')");
		js.executeScript("arguments[0].setAttribute('input','pizza')", sha0);

		

	}

}
