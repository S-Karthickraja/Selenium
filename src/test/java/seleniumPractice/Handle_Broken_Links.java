package seleniumPractice;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handle_Broken_Links {

	public static void main(String[] args) throws IOException, InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		/*
		 * 1. Link href="https://xyz.com"
		 * 2. https://xyz.com  --> server --> status code
		 * 3. Status code >=400 ---> Broken link
		 *    Status code <400 ---> not a broken link
		*/

        int noOfBrokenLinks = 0;
        List<WebElement> links = driver.findElements(By.xpath("//*[@id='broken-links']//a"));
        System.out.println("No.of links: " + links.size());

        for (WebElement linkEle : links) {
            String hrefAttVal = linkEle.getDomAttribute("href");
            if (hrefAttVal == null || hrefAttVal.isEmpty()) {
                System.out.println("href attribute value is null or empty, so not possible to check");
                continue;
            }
          
            try {
                URL linkURL = new URL(hrefAttVal);
                HttpURLConnection conn = (HttpURLConnection) linkURL.openConnection();
                conn.setConnectTimeout(3000);
                conn.setReadTimeout(3000);
                conn.connect();
               
                if (conn.getResponseCode() >= 400) {
                    System.out.println(hrefAttVal + " ==> Broken Link");
                    noOfBrokenLinks++;
                } else {
                    System.out.println(hrefAttVal + " ==> Not a Broken Link");
                }
            } catch (Exception e) {
               
            }
            
        }
        System.out.println("No of BrokenLinks: "+ noOfBrokenLinks);

        
        
	}   
	    
}
