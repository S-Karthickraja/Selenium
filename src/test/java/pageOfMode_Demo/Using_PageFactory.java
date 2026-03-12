package pageOfMode_Demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Using_PageFactory {
	WebDriver driver;
	
	//1. Constructor
	Using_PageFactory(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//2. Locators
	@FindBy(xpath = "//*[@name='username']")
	WebElement txtUserName;
	
	@FindBy(xpath = "//*[@name='password']")
	WebElement txtUserPwd;
	
	@FindBy(xpath="//*[text()=' Login ']")
	WebElement loginBtn;
	
	//3. Action
	public void setUserName(String user) {
		txtUserName.sendKeys(user);
	}
	
	public void setPassword(String pwd) {
		txtUserPwd.sendKeys(pwd);
	}
	
	public void clicklogin() {
		loginBtn.click();
	}

}
