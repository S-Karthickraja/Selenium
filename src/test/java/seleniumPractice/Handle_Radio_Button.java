package seleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_Radio_Button {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://letcode.in/radio");
		driver.manage().window().maximize();
		
		//1. Select any one
		driver.findElement(By.id("yes")).click();
		
		//2. Cofirm you can select only one radio button
		List<WebElement> radioButtons = driver.findElements(By.xpath("//input[@name='one']"));
		
		radioButtons.get(0).isSelected();
		
		int selectCount = 0;
		for(WebElement radioButton:radioButtons) {
			if(radioButton.isSelected()) {
				selectCount = selectCount+1;
			}
		}
		
		//to be continue.....

	}

}
