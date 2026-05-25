package testingpackcreate;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

public class Scripting extends Reusedmethods
{
	public void Login() throws IOException
	{
	 
	  
  driver.get(obj.getProperty("URL"));
	  
	  XP("XUN").sendKeys(obj.getProperty("UN"));
	  XP("XPWD").sendKeys(obj.getProperty("PWD"));
	  XP("XSUB").click();
	//  ss("Afterlogin");
}
	public void oneempolyee() throws InterruptedException, AWTException
	{
		Thread.sleep(2000);
		
		Actions A =new Actions(driver);
		
		A.moveToElement(XP("XPIM")).perform();
		
		Thread.sleep(2000);
		
		XP("XADD").click();
		
		Thread.sleep(1000);
		
		driver.switchTo().frame(XP("XFRAME"));
		
		Thread.sleep(1000);
		XP("XID").clear();
		
		XP("XID").sendKeys("56789");
		
		XP("XLAST").sendKeys("SAMEERA");
		XP("XFIRST").sendKeys("Bhogim");
		XP("XMID").sendKeys("meera");
		XP("XNICK").sendKeys("sam");
		
		Thread.sleep(1000);
		
		A.moveToElement(XP("XPHOTO")).click().perform();
		Thread.sleep(1000);
		StringSelection ss = new StringSelection("C:\\Users\\smr88\\OneDrive\\Pictures\\Screenshots\\Screenshot 2026-05-14 215847.png");
		
		 Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss,null);
		 Thread.sleep(1000);
		 
		 Robot R = new Robot ();
		 R.keyPress(KeyEvent.VK_CONTROL);
		    
		   R.keyPress(KeyEvent.VK_V);
		   R.keyRelease(KeyEvent.VK_CONTROL);
		   R.keyRelease(KeyEvent.VK_V);
		   Thread.sleep(1000);
		    R.keyPress(KeyEvent.VK_ENTER);
		   R.keyRelease(KeyEvent.VK_ENTER);
		    XP("XSAVE").click();
		   Thread.sleep(1000);
		   XP("XBACK").click();
		   
		 
		 
		 
		 
		
		
		
	}
	public void oneexcelemp() throws InterruptedException, AWTException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\smr88\\eclipse-workspace\\ORANGEHRM\\src\\data\\java\\Datapack\\Book1.xlsx");
		
		XSSFWorkbook w = new  XSSFWorkbook(fis);
		
		XSSFSheet sht = w.getSheet("CreateEmp");
		// String eid = sht.getRow(1).getCell(0).getStringCellValue();
		 
		int eid = (int) sht.getRow(1).getCell(0).getNumericCellValue();
		 String efirst = sht.getRow(1).getCell(1).getStringCellValue();
		 String elast = sht.getRow(1).getCell(2).getStringCellValue();
		 String emiddle = sht.getRow(1).getCell(3).getStringCellValue();
		 String enick= sht.getRow(1).getCell(4).getStringCellValue();
	
		Thread.sleep(2000);
		
		Actions A =new Actions(driver);
		
		A.moveToElement(XP("XPIM")).perform();
		
		Thread.sleep(2000);
		
		XP("XADD").click();
		
		Thread.sleep(1000);
		
		driver.switchTo().frame(XP("XFRAME"));
		
		Thread.sleep(1000);
		XP("XID").clear();
		
		XP("XID").sendKeys(String.valueOf(eid));
		
		XP("XLAST").sendKeys(efirst);
		XP("XFIRST").sendKeys(elast);
		XP("XMID").sendKeys(emiddle);
		XP("XNICK").sendKeys(enick);
		
		Thread.sleep(1000);
		
		A.moveToElement(XP("XPHOTO")).click().perform();
		Thread.sleep(1000);
		StringSelection ss = new StringSelection("C:\\Users\\smr88\\OneDrive\\Pictures\\Screenshots\\Screenshot 2026-05-14 215847.png");
		
		 Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss,null);
		 Thread.sleep(1000);
		 
		 Robot R = new Robot ();
		 R.keyPress(KeyEvent.VK_CONTROL);
		    
		   R.keyPress(KeyEvent.VK_V);
		   R.keyRelease(KeyEvent.VK_CONTROL);
		   R.keyRelease(KeyEvent.VK_V);
		   Thread.sleep(1000);
		    R.keyPress(KeyEvent.VK_ENTER);
		   R.keyRelease(KeyEvent.VK_ENTER);
		    XP("XSAVE").click();
		   Thread.sleep(1000);
		   XP("XBACK").click();
		   	
	}	

	public void multyemp() throws InterruptedException, AWTException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\smr88\\eclipse-workspace\\ORANGEHRM\\src\\data\\java\\Datapack\\Book1.xlsx");
		
		XSSFWorkbook w = new  XSSFWorkbook(fis);
		
		XSSFSheet sht = w.getSheet("CreateEmp");
		for(int y=1 ;y<=sht.getLastRowNum();y++)
		{
		int eid = (int) sht.getRow(y).getCell(0).getNumericCellValue();
		 String efirst = sht.getRow(y).getCell(1).getStringCellValue();
		 String elast = sht.getRow(y).getCell(2).getStringCellValue();
		 String emiddle = sht.getRow(y).getCell(3).getStringCellValue();
		 String enick= sht.getRow(y).getCell(4).getStringCellValue();
	
		Thread.sleep(2000);
		
		Actions A =new Actions(driver);
		
		A.moveToElement(XP("XPIM")).perform();
		
		Thread.sleep(2000);
		
		XP("XADD").click();
		
		Thread.sleep(1000);
		
		driver.switchTo().frame(XP("XFRAME"));
		
		Thread.sleep(1000);
		XP("XID").clear();
		
		XP("XID").sendKeys(String.valueOf(eid));
		
		XP("XLAST").sendKeys(efirst);
		XP("XFIRST").sendKeys(elast);
		XP("XMID").sendKeys(emiddle);
		XP("XNICK").sendKeys(enick);
		
		Thread.sleep(1000);
		
		A.moveToElement(XP("XPHOTO")).click().perform();
		Thread.sleep(1000);
		StringSelection ss = new StringSelection("C:\\Users\\smr88\\eclipse-workspace\\ORANGEHRM\\excelphoto\\"+elast +".png");
		
		 Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss,null);
		 Thread.sleep(1000);
		 
		 Robot R = new Robot ();
		 R.keyPress(KeyEvent.VK_CONTROL);
		    
		   R.keyPress(KeyEvent.VK_V);
		   R.keyRelease(KeyEvent.VK_CONTROL);
		   R.keyRelease(KeyEvent.VK_V);
		   Thread.sleep(1000);
		    R.keyPress(KeyEvent.VK_ENTER);
		   R.keyRelease(KeyEvent.VK_ENTER);
		   ss(efirst+"Before Save");
		    XP("XSAVE").click();
		   Thread.sleep(1000);
		  // ss(efirst+"After Save");
		   XP("XBACK").click();
		   driver.switchTo().defaultContent();
		   Thread.sleep(2000);
		//   ss(efirst+"Before Add");
		   System.out.println("----Employee with name" +elast+ "added sucsessfull");
		  
}
	}
	
	

	public void  editone() throws InterruptedException, AWTException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\smr88\\eclipse-workspace\\ORANGEHRM\\src\\data\\java\\Datapack\\Book1.xlsx");
		
		XSSFWorkbook w = new  XSSFWorkbook(fis);
		
		XSSFSheet sht = w.getSheet("CreateEmp");
	
		 String elast = sht.getRow(1).getCell(2).getStringCellValue();
		
		
		Thread.sleep(1000);
		
		driver.switchTo().frame(XP("XFRAME"));
		
		Thread.sleep(1000);
		driver.findElement(By.partialLinkText(elast)).click();
		
		  
//}
	}
	    
	
}

