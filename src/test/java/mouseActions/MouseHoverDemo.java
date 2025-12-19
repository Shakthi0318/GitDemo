package mouseActions;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Timeouts;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MouseHoverDemo {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver =new ChromeDriver();
		
		driver.get("https://cms-uat.greenheck.com/shop");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		
		WebElement fmp=driver.findElement(By.cssSelector(".fa-solid.fa-angle-down.pop-up-toggle"));
		WebElement pro=driver.findElement(By.xpath("//a[normalize-space()='By Product Models']"));
		
		
		Actions act=new Actions(driver);
		
		//Mouse hover
		
		//act.moveToElement(desktops).moveToElement(mac).click().build().perform();// creating action then perform 
		act.moveToElement(fmp).moveToElement(pro).click().perform(); // directly performing action
		
        System.out.println(driver.getTitle());
		driver.close();

	}

}
