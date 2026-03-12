package webDriver_Methods;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class HandleBrowserWin {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://letcode.in/window");
		driver.manage().window().maximize();
		
	/*	//1.Click on the home button
		WebElement homePage = driver.findElement(By.xpath("//button[text()='Open Home Page']"));
		System.out.println("Title of Current page: " + driver.getTitle());
		homePage.click();
		
		//2.Goto the newly opened tab
		Set<String> windowIDs = driver.getWindowHandles();
		List<String> windowList = new ArrayList<String>(windowIDs);
		String parentID = windowList.get(0);
		String ChildID = windowList.get(1);
		driver.switchTo().window(ChildID);
		System.out.println("Title of the new Page: "+ driver.getTitle());
		driver.switchTo().window(parentID);
		
		//3. Close the parent window
		driver.close();
		
		//4. Close the Child window
		driver.quit();
	*/	
		//5. Click on the multiple window button
		driver.findElement(By.xpath("//*[text()='Muiltiple windows']")).click();
		System.out.println("Parent window: "+driver.getTitle());
		Set<String> windowIDs = driver.getWindowHandles();
		/*List<String> windowsList = new ArrayList<String>(windowIDs);
		String parentID = windowsList.get(0);
		String childID1 = windowsList.get(1);
		String childID2 = windowsList.get(2);
		driver.switchTo().window(childID1);
		System.out.println("Child1 window: "+driver.getTitle());
		driver.switchTo().window(childID2);
		System.out.println("Child2 window: "+driver.getTitle());
		*/
		
		for(String WinID:windowIDs) {
			driver.switchTo().window(WinID);
			System.out.println(driver.getTitle());
		}
		driver.quit();

	}

}
