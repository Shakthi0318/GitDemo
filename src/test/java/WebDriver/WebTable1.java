package WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.math.Quantiles.Scale;

import io.github.bonigarcia.wdm.WebDriverManager;


public class WebTable1 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.techlistic.com/p/demo-selenium-practice.html");
		driver.manage().window().maximize();
		
	WebElement Row_count = driver.findElement(By.xpath("//table[@id='customers']"));
	Row_count.getSize();
	
		System.out.println(Row_count);
		
		// columns
		
		/* Dimension	col = driver.findElement(By.xpath("//table[@class='tsc_table_s13']/thead/tr/th")).getSize();
	System.out.println(col);
		
		String s=driver.findElement(By.xpath("//th[normalize-space()='Burj Khalifa']")).getText();
		System.out.println(s);*/
	}
	
	
	

}
