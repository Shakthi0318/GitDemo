package PageObjectModelPractice;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTestCase {
	
	public WebDriver driver;
	LoginPageUsingPageFactory lp;
	
	@BeforeClass
	void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	
@Test(priority=1)
	void testLogo()
	{
		lp=new LoginPageUsingPageFactory(driver);
		Assert.assertEquals(lp.checkLogoPresence(),true);
	}
	
	@Test
	void testLogin()
	{
		lp=new LoginPageUsingPageFactory(driver);
		lp.setUserName("Admin");
		lp.setPassword("admin123");
		lp.clickSubmit();
		
		Assert.assertEquals(driver.getTitle(),"OrangeHRM");
	}

}
