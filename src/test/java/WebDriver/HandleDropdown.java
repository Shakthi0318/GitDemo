package WebDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleDropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       WebDriverManager.chromedriver().setup();
       WebDriver driver = new ChromeDriver();
       
       driver.get("https://www.opencart.com/index.php?route=account/register");
       
       WebElement drop = driver.findElement(By.id("input-country"));
       
       Select s = new Select(drop);
       
      // s.selectByVisibleText("Denmark");
      // s.selectByValue("10");
       // s.selectByIndex(13);
       
       //selecting option from dropdowm without using the methods
       
      List<WebElement> allopt = s.getOptions();
      
      for (WebElement x:allopt)
      {
    	  if(x.getText().equals("Cuba"))
    	  {
    		  x.click();
    		  break;
    	  }
    	  
      }
       
       
	}

}
