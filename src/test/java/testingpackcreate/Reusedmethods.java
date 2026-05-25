package testingpackcreate;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.WebElement;
public class Reusedmethods extends excutetestcase {
	
public WebElement  XP(String K)
{
	return driver.findElement(By.xpath(obj.getProperty(K)));
}
public void ss(String e) throws IOException
{
	
	File s = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	
	File t = new File("C:\\Users\\smr88\\eclipse-workspace\\ORANGEHRM\\Testevidence\\"+e +".png");
	
	FileHandler.copy(s,t);
	
	
	
}



}



