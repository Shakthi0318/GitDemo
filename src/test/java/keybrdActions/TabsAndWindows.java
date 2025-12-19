package keybrdActions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TabsAndWindows {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
	
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://gsd.pqube.in:20443/");
		
		driver.switchTo().newWindow(org.openqa.selenium.WindowType.WINDOW); //launches the new ttab
		
		driver.get("https://github.com/");

	}

}
