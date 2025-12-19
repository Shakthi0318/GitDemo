package WebDriver;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckDropDownSortedorNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			//WebDriverManager.chromedriver().setup();
		
	ChromeOptions o = new ChromeOptions();
		
		o.addArguments("--remote-allow-origins=*");
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Shakthi\\OneDrive - PQube Business Solutions Pvt. Ltd\\Desktop\\Automation\\Drivers\\chromedriver.exe");
		
			WebDriver driver = new ChromeDriver();
			
			driver.get("https://www.twoplugs.com/");
			driver.manage().window().maximize();
			
		driver.findElement(By.xpath("//a[text()='Live Posting']")).click();
			
		WebElement d = driver.findElement(By.name("category_id"));
		Select s = new Select(d);
		
	List<WebElement> option=s.getOptions();
	
	ArrayList originallist = new ArrayList();
	ArrayList templist = new ArrayList();
	
	for(WebElement x:option)
	{
		originallist.add(x.getText());
	templist.add(x.getText());
	
	}
	System.out.println("Original list:"+ originallist);
	System.out.println("Templist:"+templist);
	
		Collections.sort(templist); // sorting
		
		System.out.println("Original list:"+originallist);
		System.out.println("Temp list after:"+templist);
		
		if(originallist.equals(templist))
		{
			System.out.println("sorted..");
		}
		else {
			System.out.println("not sorted");
		}
	}

}
