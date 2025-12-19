package PageObjectModelPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageUsingPageFactory {
	
	public WebDriver driver;
	
	LoginPageUsingPageFactory(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	//WebElement locators + Identification
	@FindBy(xpath="//img[@alt='company-brading']")
	WebElement logo;
	
	@FindBy(name="username")
	WebElement text_username;
	
	@FindBy(name="password")
	WebElement text_password;
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement btn_submit;
	

	
	//Action methods
	
		public void setUserName(String username)
		{
			text_username.sendKeys(username);
		}
		
		public void setPassword(String password)
		{
			text_password.sendKeys(password);
		}
		
		public void clickSubmit()
		{
			btn_submit.click();
		}
		
		public boolean checkLogoPresence()
		{
			boolean status= logo.isDisplayed();
			return status;
		}

}
