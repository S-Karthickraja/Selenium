package seleniumPractice;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_Alerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://letcode.in/alert");
		driver.manage().window().maximize();
		
		//1. Simple alert
		driver.findElement(By.id("accept")).click();
		Alert simpleAlert = driver.switchTo().alert();
		System.out.println(simpleAlert.getText());
		simpleAlert.accept();
		System.out.println("Simple alert handle successfully");
		
		Thread.sleep(1000);
		//2. Confirm alert
		driver.findElement(By.id("confirm")).click();
		Alert confirmAlert = driver.switchTo().alert();
		System.out.println(confirmAlert.getText());
		//confirmAlert.accept();
		//System.out.println("Alert is accepted");
		confirmAlert.dismiss();
		
		//3. Type your name and accept
		driver.findElement(By.id("prompt")).click();
		Alert promptAlert = driver.switchTo().alert();
		promptAlert.getText();
		promptAlert.sendKeys("Karthickraja");
		promptAlert.accept();
		
		String prmptMsg = driver.findElement(By.id("myName")).getText();
		System.out.println(prmptMsg);
		
		
	}

}
