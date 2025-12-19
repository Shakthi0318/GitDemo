package WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleiFrme {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.selenium.dev/selenium/doc/api/java/index.html?overview-summary.html");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[@class='name']")).click();
		
	// driver.switchTo().frame(e); // Frame method
		
		//1st frame
		driver.switchTo().frame("packageListFrame");
		driver.findElement(By.xpath("//a[@class='name']")).click();
		driver.switchTo().defaultContent(); // returns to main page
		
		//2nd frmae
		driver.switchTo().frame("packageFrame");
		driver.findElement(By.xpath("//a[@class='name']")).click();
		driver.switchTo().defaultContent(); // returns to main page
		
		//3rd  frmae
				driver.switchTo().frame("packageFrame");
				driver.findElement(By.xpath("//a[@class='name']")).click();
				driver.switchTo().defaultContent(); // returns to main page
		
		
		
		
	}

}
