package WebDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LaunchBrowser {
	
   public static void main(String[] args) {
	
	   //** using WebDriverManager **//
	   
	   WebDriverManager.chromedriver().setup();
	   WebDriver driver=new ChromeDriver();
	   
	   driver.get("https://www.naukri.com/");
	  
	   
	  System.out.println("Title of the webpage is:"+driver.getTitle());
      
	  System.out.println("Current URL of the Webpage is:"+driver.getCurrentUrl());
   
	  System.out.println(driver.getPageSource());
   }
   

}
