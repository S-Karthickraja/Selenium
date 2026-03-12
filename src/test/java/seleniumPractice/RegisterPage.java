package seleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class RegisterPage {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
		
		//1. Enter the Full Name
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("karthi"+Keys.TAB);
		driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("S");
		
		//2. Enter EmailID
		driver.findElement(By.xpath("//div[@id='eid']//input")).sendKeys("abc123@gmail.com"+Keys.ENTER);
		
		//3. Enter the PhonNo
		driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("1234567890"+Keys.ENTER);
		
		//4. Select the Gender
		String male = driver.findElement(By.xpath("//label[text()=' Male ']")).getText();
		String female = driver.findElement(By.xpath("//label[text()=' FeMale']")).getText();
		
		if(male.equalsIgnoreCase(male)) {
			driver.findElement(By.xpath("//input[@value='Male']")).click();
			System.out.println("Male is click Successfully");
		}
		else {
			driver.findElement(By.xpath("//input[@value='FeMale']")).click();
			System.out.println("Female is click Successfully");
		}
		
		//5. Select all the hobbies
		List<WebElement> hob = driver.findElements(By.xpath("//div[@class='form-group']//input[@type='checkbox']"));
		/*for(WebElement x : hob) {
			x.click();
		*/
		System.out.println(hob.size());
		// Select first two chechboxes
		for(int i = 0; i<hob.size()-1; i++) { //0<3-1 ==> 0<2
			hob.get(i).click();
		}
		
		//6. Select Multiple languages
		driver.findElement(By.id("msdd")).click();
		
		//Size of the lang
		List<WebElement> lang = driver.findElements(By.xpath("//ul[contains(@style, 'list-style:none')]//li"));
		System.out.println("Total num of lang is: " + lang. size());
		
		//Printing all the lang
		/*for(int i = 0; i<lang.size(); i++) {
			System.out.println(lang.get(i).getText());
		}*/
		
		for(WebElement Languages : lang) {
			System.out.println(Languages.getText());
		}
		// Select First 4 languages
		for(int i = 0; i<4; i++) {
			lang.get(i).click();
		}
		System.out.println("Selected Successfully");
		
		//Select last 4 languages
		for(int i = 37; i<lang.size(); i++) {
			lang.get(i).click();
		}
		System.out.println("Last four languages Selected Sucessfully");
		
		//deselect thr language
		Thread.sleep(10);
		
		driver.findElement(By.xpath("//span[contains(@style, 'cursor: pointer;')]")).click();
		
		
		//7. Select the skills by using three inbuilt method
		
		//driver.findElement(By.id("Skills")).click();
		List<WebElement> country = driver.findElements(By.xpath("//select[@id='Skills']/option"));
		System.out.println("Number of Skills in the dropdown: "+country.size());
		
		//selectByIndex()
		/*WebElement country = driver.findElement(By.xpath("//select[@id='Skills']//option"));
		Select drpCountry = new Select(country);
		drpCountry.selectByContainsVisibleText("va");
		*/
		//driver.findElement(By.xpath("//*[text()='C++']")).click();
		WebElement sel = driver.findElement(By.xpath("//select[@id='Skills']"));
		Select drpCountry = new Select(sel);
		//drpCountry.selectByContainsVisibleText("va");
		//drpCountry.selectByIndex(1);
		drpCountry.selectByVisibleText("Javascript");
		
		for(WebElement crty:country) {
			System.out.println(crty.getText());
		}
		
		
	}
	

}
