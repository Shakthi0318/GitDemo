package WebDriver;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutoSuggestDropDown_Bingsearch {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
	//	WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		driver.get("https://www.bing.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("sb_form_q")).sendKeys("selenium");
		
		List<WebElement> list= driver.findElements(By.xpath("//li[@class ='sa_sg']//span"));
     
		System.out.println(list.size());
		
		
		for(WebElement i:list) {
			if(i.getText().contains("download"))
					{
				i.click();
				break;
				
					}
		}
		
	}

}
