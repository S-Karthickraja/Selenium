package seleniumPractice;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handle_Resizable {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Resizable.html");
		driver.manage().window().maximize();
        
        WebElement resize = driver.findElement(By.xpath("//div[@id='resizable']//div[3]"));
		System.out.println(resize.getLocation());
		Actions act = new Actions(driver);
		Thread.sleep(1000);
		act.dragAndDropBy(resize, -250, 200).build().perform();
		System.out.println("After Resize: "+resize.getLocation());

		
	}

}
