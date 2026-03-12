package seleniumPractice;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleScreenShot {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File sourceFile = ts.getScreenshotAs(OutputType.FILE);
		File targetFile = new File(System.getProperty("user.dir")+"\\Screenshot\\fullpage.png");
		sourceFile.renameTo(targetFile);
		
		
		//2. capture the screenshot of specific section
		WebElement svgEle = driver.findElement(By.xpath("//*[@id='HTML14']"));
		File sourceFile1 = svgEle.getScreenshotAs(OutputType.FILE);
		File targertFile = new File(System.getProperty("user.dir")+"\\Screenshot\\svgEle.png");
		sourceFile1.renameTo(targertFile);
		
		

	}

}
