package airline_Booking_Demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BookingAirlineDemo {
	WebDriver driver;
	@BeforeTest
	void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
	}
	@Test
	void bookingAirline() {
		
		//1. Select the departure City
		WebElement departureCity = driver.findElement(By.xpath("//*[@name='fromPort']"));
		Select select = new Select(departureCity);
		select.selectByValue("Mexico City");
		
		//2. Select the destination city
		WebElement destinationCity = driver.findElement(By.xpath("//*[@name='toPort']"));
		Select select1 = new Select(destinationCity);
		select1.selectByValue("London");
	}

}
