package seleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandleSelectable {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Selectable.html");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[text()='Serialize ']")).click();
		List<WebElement> serial = driver.findElements(By.xpath("//*[@id='Serialize']//ul//li"));
		Actions act = new Actions(driver);
		act.keyDown(Keys.CONTROL).click(serial.get(0)).click(serial.get(1)).build().perform();
		



	}

}
