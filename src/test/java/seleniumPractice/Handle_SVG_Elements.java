package seleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_SVG_Elements {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement headling = driver.findElement(By.id("HTML14"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", headling);
		
		String element = driver.findElement(By.xpath("//*[local-name()='circle' and @stroke='black']")).getTagName();
		System.out.println("Name of SVG Element is: "+element);
		
		List<WebElement> allElement = driver.findElements(By.xpath("//*[local-name()='svg']//*"));
		for(WebElement ele:allElement) {
			System.out.println("Tag names are: "+ele.getTagName());
		}

	}

}
