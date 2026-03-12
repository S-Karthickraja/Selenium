package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class HandleSlider {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Slider.html");
		driver.manage().window().maximize();
		
		WebElement slider = driver.findElement(By.xpath("//div[@id='slider']//a"));
		Actions act = new Actions(driver);
		System.out.println("Before slider: " +slider.getLocation());
		//slider.getLocation().getX() or .getY()
		act.clickAndHold(slider).moveToLocation(485, 281).release().build().perform();
		System.out.println("After Slider:" +slider.getLocation());
		
		System.out.println("Before slider: " +slider.getLocation());
		Thread.sleep(5000);
		act.clickAndHold(slider).moveToLocation(200, 281).release().build().perform();
		System.out.println("After Slider:" +slider.getLocation());
		

	}

}
