package webDriver_Methods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionMethods {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver. manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//isDisplay()
		boolean dis_Status = driver.findElement(By.xpath("//*[normalize-space (text())= 'GUI Elements']")).isDisplayed();
		System.out.println("The element is display or not: "+ dis_Status);
		
		//isEnabled()
		boolean Ena_Status = driver.findElement(By.id("name")).isEnabled();
		System.out.println("The filled is enable or disable: " + Ena_Status);
		
		//isSelected()
		WebElement Sel_Male = driver.findElement(By.id("male"));
		WebElement Sel_Female =driver.findElement(By.id("female"));
		System.out.println("Before Select......");
		System.out.println(Sel_Male.isSelected());
		System.out.println(Sel_Female.isSelected());
		System.out.println("After Select.....");
		Sel_Male.click();
		System.out.println(Sel_Male.isSelected());
		System.out.println(Sel_Female.isSelected());

	}

}
