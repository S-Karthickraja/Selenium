package seleniumPractice;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FileUploadWoUsingSendKeys {

	public static void main(String[] args) throws AWTException, InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.automationtesting.in/FileUpload.html");
		driver.manage().window().maximize();
		
		//1. Using SendKeys()
		/*String filepath = "C:\\Users\\2141602\\Downloads\\SQL-cheat-sheet.pdf";
		driver.findElement(By.id("input-4")).sendKeys(filepath);
		*/
		
		//2. Without Using sendKeys()
		
		//driver.findElement(By.id("file-upload"));
		WebElement chooseFile = driver.findElement(By.id("input-4"));
		Actions act = new Actions(driver);
		//act.click(chooseFile).build().perform();
		act.moveToElement(chooseFile).click().build().perform();
		Thread.sleep(5000);
		
		//i. Copy the filepath into clipboard(Ctrl+c)
		String filepath = "C:\\Users\\2141602\\Downloads\\SQL-cheat-sheet.pdf";
		StringSelection filepathSelection = new StringSelection(filepath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filepathSelection, null);
		Thread.sleep(5000);
		
		//ii. Paste the filepath in folder name(Ctrl+v)
		Robot rb = new Robot();
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_V);
		rb.keyRelease(KeyEvent.VK_CONTROL);
		
		//iii. click Enter
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		
	}

}
