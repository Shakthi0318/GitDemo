package WebDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleCheckbox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://itera-qa.azurewebsites.net/home/automation");
		
		//Specific checkbox
		// driver.findElement(By.xpath("//input[@id='monday']")).click();
		
		// select all the checkbox
		
		List <WebElement> ch =driver.findElements(By.xpath("//input[@type='checkbox' and contains (@id,'day')]"));
		// //input[@type='checkbox' and contains(@id,'monday')
		System.out.println(ch.size());
		
		// for loop
		
		//for(int i=0; i<=selD.size(); i++)
		//{
		//	selD.get(i).click();
		//}
		
		// for each loop
	//	for(WebElement a :ch)
	//	{
	//		a.click();
			
					
	//	}
		
		// Multiple checkbox by choice // monday and sunday
		
		// for(WebElement a :ch)
		//	{
		//	String selectname =a.getAttribute("id");
		//		if(selectname.equals("monday")|| selectname.equals ("sunday"))
		//		{
			//		a.click();
		//		}
				
					// select last 2 checkbox
		
		// Total no of checkbox  - no of checkbox want to select = starting index
		//7-2
		
	int	totalcheckbox=ch.size();
	
	/*for(int i=totalcheckbox-2; i<totalcheckbox; i++)
	{
		ch.get(i).click();
	}*/
		
		// select first 2 checkbox
		
		for (int i = 0; i<totalcheckbox ; i++)
		{
		
		if(i<3)
			
		{
			ch.get(i).click();
			
		}	
		}
	}
		
	
	}


