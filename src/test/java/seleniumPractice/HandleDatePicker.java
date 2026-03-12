package seleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleDatePicker {

	static void selectFutureDate(WebDriver driver, String month, String year, String date) {
		while (true) {
			// Actual Year
			String currentYear = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']//span[2]")).getText();
			// Actual Month
			String currentMonth = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']//span[1]"))
					.getText();

			if (currentMonth.equals(month) && currentYear.equals(year)) {
				break;
			}

			// Click to next button
			driver.findElement(By.xpath("//a[@title='Next']//span")).click();

		}
		// Select the date
		List<WebElement> allDates = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
		for (WebElement dt : allDates) {
			if (dt.getText().equals(date)) {
				dt.click();
				break;
			}
		}
	}

	static void selectPastDate(WebDriver driver, String month, String year, String date) {
		while (true) {
			// Actual Year
			String currentYear = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']//span[2]")).getText();
			// Actual Month
			String currentMonth = driver.findElement(By.xpath("//div[@class='ui-datepicker-title']//span[1]"))
					.getText();

			if (currentMonth.equals(month) && currentYear.equals(year)) {
				break;
			}

			// Click to previous button
			driver.findElement(By.xpath("//a[@title='Prev']//span")).click();

		}
		// Select the date
		List<WebElement> allDates = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
		for (WebElement dt : allDates) {
			if (dt.getText().equals(date)) {
				dt.click();
				break;
			}
		}
	}

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().window().maximize();
		driver.findElement(By.id("datepicker1")).click();

		/*String date = "21";
		String month = "May";
		String year = "2026";

		selectFutureDate(driver, month, year, date);
		*/
		selectPastDate(driver, "May", "2024", "21");
	}

}
