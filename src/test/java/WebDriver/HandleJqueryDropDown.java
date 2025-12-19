package WebDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleJqueryDropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
         
        driver.get("https://www.jqueryscript.net/demo/Drop-Down-Combo-Tree/");
        
        driver.manage().window().maximize();
        
     driver.findElement(By.id("justAnInputBox")).click();
     
    // selectChoiceValues(driver,"choice 1");
    //  selectChoiceValues(driver,"choice 1", "choice 2", "choice 2 1");
     
     selectChoiceValues(driver, "all");
  
      
      
        
	}
	
	public static void selectChoiceValues(WebDriver d, String... value )
	{
		
		List<WebElement> m = d.findElements(By.xpath("//span[@class='comboTreeItemTitle']"));
		
		if(!value[0].equalsIgnoreCase("all"))
		{
			
			for(WebElement item :m)
			{
				String text = item.getText();
				
				for(String val:value)
				{
					if(text.equals(val))
					{
						item.click();
						break;
					}
				}
			}
		
		}
		else
			
		{
			try {
				
				for(WebElement item :m)
				{
					item.click();
				}
				
			}
			catch(Exception e)
			{
				
			}
				
			}
		}
		
	}


