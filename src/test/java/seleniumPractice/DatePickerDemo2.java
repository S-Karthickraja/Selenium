package seleniumPractice;

import java.time.Duration;
import java.time.Month;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePickerDemo2 {
	
	//User define method for converting month from string---> month
	static Month convertMonth(String month) {
	    HashMap<String, Month> monthMap = new HashMap<>();
	    monthMap.put("Jan", Month.JANUARY);
	    monthMap.put("Feb", Month.FEBRUARY);
	    monthMap.put("Mar", Month.MARCH);
	    monthMap.put("Apr", Month.APRIL);
	    monthMap.put("May", Month.MAY);
	    monthMap.put("Jun", Month.JUNE);
	    monthMap.put("Jul", Month.JULY);
	    monthMap.put("Aug", Month.AUGUST);
	    monthMap.put("Sep", Month.SEPTEMBER);
	    monthMap.put("Oct", Month.OCTOBER);
	    monthMap.put("Nov", Month.NOVEMBER);
	    monthMap.put("Dec", Month.DECEMBER);

	    Month vmonth = monthMap.get(month);
	    if (vmonth == null) {
	        System.out.println("Invalid Month....");
	    }
	    return vmonth;
	}

	public static void main(String[] args) throws InterruptedException {
	    WebDriver driver = new ChromeDriver();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get("https://testautomationpractice.blogspot.com/");
	    driver.manage().window().maximize();

	    driver.findElement(By.id("txtDate")).click();

	    String date = "27";
	    String month = "Apr";
	    String year = "2016";

	    // Select the Year
	    WebElement yr = driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
	    Select sel = new Select(yr);
	    sel.selectByVisibleText(year);

	    while (true) {
	        Thread.sleep(1000);

	        // Re-fetch month dropdown and options
	        WebElement monthDropdown = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
	        List<WebElement> displayMonth = monthDropdown.findElements(By.tagName("option"));

	        String selectedMonthText = null;

	        for (WebElement mon : displayMonth) {
	            if (mon.getText().equalsIgnoreCase(month)) {
	            	selectedMonthText = mon.getText(); // Store text instead of WebElement
	                mon.click();
	                break;
	            }
	        }

	        Thread.sleep(1000);

	        Month expectedMonth = convertMonth(month); //Apr ----> April
	        Month currentMonth = convertMonth(selectedMonthText); //Apr ---> April

	        int result = expectedMonth.compareTo(currentMonth);
	        if (result < 0) {
	            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
	        } else if (result > 0) {
	            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
	        } else {
	            break;
	        }
	    }

	    // Select the Date
	    List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td"));
	    for (WebElement dt : allDates) {
	        if (dt.getText().equals(date)) {
	            dt.click();
	            break;
	        }
	    }
	}

}
