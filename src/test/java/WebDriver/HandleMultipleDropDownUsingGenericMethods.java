package WebDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleMultipleDropDownUsingGenericMethods {
	
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
		
		driver.get("https://login.greenheck.com/Account/CreateAccount?returnUrl=%2Fconnect%2Fauthorize%2Fcallback%3Fclient_id%3DcG-bAOeaUS%26redirect_uri%3Dhttps%253A%252F%252Fwww.greenheck.com%252FSitefinity%252FAuthenticate%252FOpenID%252Fsignin-custom1%26response_mode%3Dform_post%26response_type%3Did_token%2520token%26scope%3Dopenid%2520profile%2520email%26state%3DOpenIdConnect.AuthenticationProperties%253DAKM_CnVGSHcSG2ThHdNqrSBkS-WY78BbwFKGhLhk-KMsgSWwraEfvCJhNtbddHYOZwLH8CtH1csr4oqPeTG5dDuy6kbAA13B4YDOYz1Q-kiNu1Fy8bDvHQD8OirBgAQ1xKre_VoX43h7qyGiKRRpo29sJIdoxejMmpLa8FacUWwcoiMu6Wg12Xf9zBLbJQBQ4vj2bf9er2muSkAy_d4EstjuGKb7uKTPSyJNFNHGgDERj7AyPLrd2awbOPXh0WU59QxC0WH8kDc7gVspfmYbDGD0pe7ZtE1wjTethkx-lkz-"
				+ "i2gejOM-McR1koQ3bUV3-pBqIVYfOjYBiK1HDrs_phRVnWUSQHNHZE_3NSyLCc74J5qNn1HILPrD09T8bJnq5wnlcNFsEyiWazx7XPV7ow%26nonce%3D637992672238251866."
				+ "MjYzNzg0YTktNDk3YS00ZjcxLTljY2UtMTZhYTJkNTZmMGQ2NTQzNWQ0ZDgtODFmMi00YmRhLWI4ZTMtNmYxMDNmYTEzOGJh%26ui_locales%3Den");
		
		//Approach1
	//	Select a = new Select(driver.findElement(By.name("Country")));
		//a.selectByVisibleText("USA");
//		Select a1 = new Select(driver.findElement(By.name("State")));
		//a1.selectByVisibleText("Alaska");

		// Approach2
		
	WebElement c = driver.findElement(By.name("Country"));
	selectOptionFromDropDown(c, "India");
	WebElement	s= driver.findElement(By.name("State"));
	selectOptionFromDropDown(s,"Goa");
	}

	
	
            public static void selectOptionFromDropDown(WebElement a, String value)
            {
            	Select s = new Select(a);
            	
            	 List<WebElement> allopt = s.getOptions();
                 
                 for (WebElement x:allopt)
                 {
               	  if(x.getText().equals(value))
               	  {
               		  x.click();
               		  break;
            	
            }
                 }
            }
            
}

