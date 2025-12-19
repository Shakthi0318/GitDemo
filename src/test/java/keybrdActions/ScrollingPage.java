package keybrdActions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollingPage {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = driver;
		
		//Scenario1: scroll down page by pixel number
	//	js.executeScript("window.scrollBy(0,3000)", "");
	//	System.out.println(js.executeScript("return window.pageYOffset;"));
		
	//	Scenario 2: scroll down the page till required place or particular area
	
		/*WebElement f = driver.findElement(By.xpath("//td[normalize-space()='India']"));
		
		js.executeScript("arguments[0].scrollIntoView()", f);
		
		System.out.println(js.executeScript("return window.pageYOffset;")); */
		
	//	Scenario 3: Scroll down till end of the page/document
		
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		

		Thread.sleep(3000);
		// ths is for initial
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		
		
	}

}
