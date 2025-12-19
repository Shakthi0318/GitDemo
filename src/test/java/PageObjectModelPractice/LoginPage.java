 package PageObjectModelPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	public WebDriver driver;
	
	
	
	// Contructor
	
	LoginPage(WebDriver driver1)
	{
		driver=driver1;
	}

	//locators
	
	By logo_locator=By.xpath("//img[@alt='company-branding']");
	By text_username_locator = By.xpath("//input[@placeholder='Username']");
	By text_password_locator = By.xpath("//input[@placeholder='Password']");
	By btn_submit_locator =By.xpath("//button[normalize-space()='Login']");

	//Action methods
	
	public void setUserName(String username)
	{
		driver.findElement(text_username_locator).sendKeys(username);
	}
	
	public void setPassword(String password)
	{
		driver.findElement(text_password_locator).sendKeys(password);
	}
	
	public void clickSubmit()
	{
		driver.findElement(btn_submit_locator).click();
	}
	
	public boolean checkLogoPresence()
	{
		boolean status= driver.findElement(logo_locator).isDisplayed();
		return status;
	}
}
