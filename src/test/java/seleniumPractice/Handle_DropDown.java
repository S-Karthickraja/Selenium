package seleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Handle_DropDown {

	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://letcode.in/dropdowns");
		driver.manage().window().maximize();
		
		//1. Select using Select Methods
		WebElement drpFruitsEle = driver.findElement(By.id("fruits"));
		Select fruits = new Select(drpFruitsEle);
		fruits.selectByVisibleText("Apple");
		fruits.selectByIndex(1);
		fruits.selectByValue("3");
		WebElement firstSelectedOptions = fruits.getFirstSelectedOption();
		System.out.println(firstSelectedOptions.getText());
		
		String selectedFruits = driver.findElement(By.xpath("//*[@class='notification is-success']//p")).getText();
		System.out.println(selectedFruits);
		
		//2. Select mutiple values
		List<WebElement> heros = driver.findElements(By.xpath("//*[@id='superheros']//*"));
		System.out.println("No of Heros: "+heros.size());
		
		for(WebElement option:heros) {
			String allOptions = option.getText();
			System.out.println("Heros are.... "+allOptions);
		
		    if(allOptions.equals("Ant-Man") || allOptions.equals("Daredevil") || allOptions.equals("Iron Man")) {
		    	option.click();
		}
		}
		
		//3. Select the last programming language and print all the options
		
		WebElement lang =  driver.findElement(By.id("lang"));
		Select select = new Select(lang);
		List<WebElement> langs = select.getOptions();
		for( WebElement option:langs) {
			String op = option.getText();
			System.out.println(op);
			
			if(op.equals("C#")) {
				option.click();
			}
		}
		
		//4. Select India using value & print the selected value
		WebElement country = driver.findElement(By.id("country"));
		Select sel = new Select(country);
		sel.selectByValue("India");
		System.out.println("Selected value: " + sel.getFirstSelectedOption().getText());
		
		
	}

}