package seleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleScrollingBar {


	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//1. Scroll down page by pixel number
		/*js.executeScript("window.scrollBy(0,1500)");
		//System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//2. Scroll the page till element is visible
		WebElement scr = driver.findElement(By.xpath("//div[@id='HTML17']//h2"));
		js.executeScript("arguments[0].scrollIntoView();", scr);
		
		driver.findElement(By.id("comboBox")).click();
		WebElement scroll_Ele = driver.findElement(By.xpath("//div[@id='dropdown']//div"));
		js.executeScript("arguments[0].scrollIntoView();",scroll_Ele);
		//WebElement target_Ele = scroll_Ele.findElement(By.xpath("//div[@id='dropdown']//div[140]"));
		//target_Ele.click();
		
		//3. Scroll page till end of the page
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//4. Scroll up to initial position
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		*/
		
		//5. ZoomInZoomOut
		js.executeScript("document.body.style.zoom='50%'");
		

	}

}
