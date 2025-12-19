package mouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DoubleClickActions {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().window().maximize();
		
		driver.switchTo().frame("iframeResult"); //switch to frame
		
		WebElement f1 =driver.findElement(By.xpath("//input[@id='field1']"));
		f1.clear();

		f1.sendKeys("Welcome");
		
		WebElement btn =driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		Actions act = new Actions(driver);
		act.doubleClick(btn).build().perform();  // double click action
		
		//Validation
		
	WebElement f2=	driver.findElement(By.xpath("//input[@id='field2']"));
	String copy = f2.getAttribute("value");
	// f2.getText() // this will not work beacuse there is no inner text 
	System.out.println("Copied second text:"+ copy);
		
	if(copy.equals("Welcome"))
	{
		System.out.println("test pass...!!");
	}else
	{
		System.out.println("test fail...:(");
	}
		
	}

}
