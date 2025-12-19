package WebDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import javax.swing.text.html.HTMLDocument.Iterator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleBrowserWindows {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		
		
		driver.get("https://mmcportal.pqube.in:20443/");
		
		// getWindowHandle() ----> returns the ID of browser which string format
		
	//	String singleid= driver.getWindowHandle();
	//	System.out.println(singleid);
	
		
	driver.findElement(By.xpath("//ul[@class='top-menu notmobile' ]//span")).click();
	 
		
		//getWindowHandles() ----> returns multiple ID of the browser
         
		
		Set< String> mul= driver.getWindowHandles(); // returns multipl browser window
		
	
		
		// iterator method
	/*	java.util.Iterator<String> it = mul.iterator();
		
		String parentID=it.next();
		String childID=it.next();
		
		System.out.println(parentID);
		*/ //System.out.println(childID);  
		
		
		// Array List - 2nd method
	List<String>	mulList = new ArrayList(mul);
	
/*String paretWindowID	= mulList.get(0);
String childWindowID	= mulList.get(1);
       System.out.println(paretWindowID);
        System.out.println(childWindowID); 
        
        //How to use window ids for switching 
        
       driver.switchTo().window(paretWindowID);
       System.out.println(driver.getTitle());
     
       driver.switchTo().window(childWindowID);
       System.out.println(driver.getTitle());
       
       */
       //For each loop
       
      /* for(String s:mulList)
       {
    	  // System.out.println(s);
    	 String title= driver.switchTo().window(s).getTitle();
    	 System.out.println(title);
    	  
       }*/
       
     //  driver.close(); // Particular browser
      // driver.quit(); // all the browser
       
	 for(String s:mulList)
    {
 	  // System.out.println(s);
 	 String title= driver.switchTo().window(s).getTitle();
 	 if(title.equals("Help centre home"))
 	 {
 		 driver.close();
 	 }
 	  
    }
	}

}
