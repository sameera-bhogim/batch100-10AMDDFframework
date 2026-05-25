package basepack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Base {
	
	WebDriver driver;
	
	@BeforeClass
	
	public void open() {
		
		driver =new ChromeDriver();
		
		driver.get("chrome://settings/help");
	}
	
	@Test
	public void mehtod() {
		
	}
	
	

}
