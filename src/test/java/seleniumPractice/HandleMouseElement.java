package seleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandleMouseElement {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://vinothqaacademy.com/mouse-event/");
		driver.manage().window().maximize();
		
		//1. Drag and Drop
		WebElement dragEle = driver.findElement(By.id("draggableElement"));
		WebElement dropEle = driver.findElement(By.id("droppableElement"));
		Actions act = new Actions(driver);
		//act.dragAndDrop(dragEle, dropEle).build().perform();
		act.clickAndHold(dragEle).moveToElement(dropEle).release(dropEle).build().perform();
		
		//2. ToolTip
		WebElement text = driver.findElement(By.id("textbox"));
		act.moveToElement(text).build().perform();
		System.out.println(text.getDomAttribute("title"));
		Thread.sleep(1000);
		//3. DoubleClick
		WebElement doubleClk = driver.findElement(By.id("dblclick"));
		act.doubleClick(doubleClk).perform();
		String value = driver.findElement(By.id("demo")).getText();
		if(value.equals("Double Click Action is Performed")) {
			System.out.println("Test Passed");
		}
		else {
			System.out.println("Test Failed");
		}
		
		//4. RightClick
		WebElement rghtClick = driver.findElement(By.id("rightclick"));
		act.contextClick(rghtClick).perform();
		Thread.sleep(5000);
		List<WebElement> webPages = driver.findElements(By.xpath("//div[@id='myDiv']//ul//center//a"));
		for(WebElement wp:webPages) {
			System.out.println(wp.getText());
		}
			
		Thread.sleep(5000);
		driver.findElement(By.linkText("Alert Popup")).click();
			

	}

}
