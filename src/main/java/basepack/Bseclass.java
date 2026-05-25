package basepack;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Bseclass {
	
	public static WebDriver driver;
	public static Properties obj;
	
	@BeforeClass
  public void openbrow() throws IOException {
		  System.setProperty("webdriver.chrome.driver", "C:\\Users\\smr88\\eclipse-workspace\\ORANGEHRM\\MyBrowser\\chromedriver.exe");
		
	       driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      
	     FileInputStream   f = new FileInputStream("C:\\Users\\smr88\\eclipse-workspace\\ORANGEHRM\\src\\data\\java\\Datapack\\inputData");
	   obj = new Properties();
	   obj.load(f);
	//String K =  obj.getProperty("R");
	//System.out.println(K);
         //  obj.load(f);
         
 }

 // @Test
 // public void login() {
 // driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
      
   
    //  driver.findElement(By.name("txtUserName")).sendKeys("selenium");
      
    //  driver.findElement(By.name("txtPassword")).sendKeys("selenium");
     // driver.findElement(By.name ("Submit")).click();
	  
	
  }
 // @AfterClass
  //public void closebrow() {
	//driver.quit();
	  
	//System.out.println("test case are excute succssesfull");  
 // }

 

//
