package WebDriver;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CaptureScreenShots {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		//WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.youtube.com/watch?v=ky0plZ8GRmU&list=PLUDwpEzHYYLtEENXAFbVPrLeLNHM6OLk7&index=26");
		driver.manage().window().maximize();
		
		//ScreenShot of portion of the page or specific portion
		
		WebElement section =driver.findElement(By.xpath("//tp-yt-app-drawer[@id='guide']//div[@id='contentContainer']"));
		File src = section.getScreenshotAs(OutputType.FILE);
		
		// File trg = new File("\"C:\\\\Users\\\\Shakthi\\\\Desktop\\\\Automation\\\\Drivers\\\\Image.png)
		// FileUtils.copyFile(src, trg)
		FileUtils.copyFile(src, new File("C:\\Users\\Shakthi\\Desktop\\Automation\\ScreenShot\\Image.png"));
		
		
	}

}
