package seleniumPractice;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class Handle_Checkboxes {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.techlistic.com/p/selenium-practice-form.html");
		driver.manage().window().maximize();
		
		//1. Select the Specific element
		/*driver.findElement(By.id("profession-1")).click();
		driver.findElement(By.id("tool-2")).click();
		
		//2. Select all the Checkboxes
		List<WebElement> proCheckBox = driver.findElements(By.xpath("//div[@class='control-group'][6]//input"));
		int no_Of_Boxes = proCheckBox.size();
		System.out.println("No of Professional: "+no_Of_Boxes);
		
		for(int i =0; i<no_Of_Boxes; i++) {
			proCheckBox.get(i).click();
		}
		
		List<WebElement> autoTools = driver.findElements(By.xpath("//div[@class='control-group'][7]//input"));
		System.out.println("No of Tools: "+ autoTools.size());
		
		for(WebElement toolsCheckbox:autoTools) {
			toolsCheckbox.click();
		}
		
		
		//3. Select the last one in Tools WebElement
		List<WebElement> autoTools = driver.findElements(By.xpath("//div[@class='control-group'][7]//input"));
		System.out.println("No of Tools: "+ autoTools.size());
		for(int i=1; i<=autoTools.size()-1; i++) {
			autoTools.get(i).click();
		}
		*/
		//4. Unselect checkboxs if they are selected 
		List<WebElement> autoTools = driver.findElements(By.xpath("//div[@class='control-group'][7]//input"));
		System.out.println("No of Tools: "+ autoTools.size());
		for(int i=0; i<autoTools.size()-1; i++) {
			autoTools.get(i).click();
		}	
			Thread.sleep(1000);
			for(int i=0; i<autoTools.size(); i++) {
				if(autoTools.get(i).isSelected()) {
					autoTools.get(i).click();
				}
		}
		

	}

}
