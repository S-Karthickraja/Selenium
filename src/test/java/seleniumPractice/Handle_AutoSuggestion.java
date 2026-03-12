package seleniumPractice;

import java.awt.AWTException;
import java.awt.Robot;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handle_AutoSuggestion {

	public static void main(String[] args) throws InterruptedException, AWTException {


		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.htmlelements.com/demos/dropdownlist/auto-complete/");
		driver.manage().window().maximize();
		
		WebElement frame = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		driver.switchTo().frame(frame);
		
		//driver.findElement(By.id("dropDownListdf8a")).sendKeys("F");
		
		driver.findElement(By.xpath("//*[@smart-id='dropDownButton']")).click();
		

		Thread.sleep(2000);
		List<WebElement> smartDropDown = driver.findElements(By.xpath("//div[@smart-id='itemContainer']//span[1]"));
		System.out.println(smartDropDown.size());
		
		//Xpath://div[@class='smart-list-items-inner-container']//smart-list-item/div/div/span[2]
		//Xpath://*[@class='smart-element smart-list-item']
		
		for( WebElement allOptions:smartDropDown) {
			//Thread.sleep(2000);
			Actions act = new Actions(driver);
			//act.moveToElement(allOptions).sendKeys(Keys.ARROW_DOWN).perform();
			Thread.sleep(1000);
			//System.out.println("All Options: "+allOptions.getText());
			act.sendKeys("F").perform();
			if(allOptions.getText().equalsIgnoreCase("Frappuccino")) {
				allOptions.click();
				break;
			}
			
			
			
		  
			 
		}
		
		/*for (int i = 0; i<smartDropDown.size(); i++) {
			smartDropDown.get(i).getText();
		}*/
		
		
	}	

}
