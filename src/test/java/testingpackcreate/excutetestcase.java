package testingpackcreate;




import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import basepack.Bseclass;



@Test
public  class excutetestcase extends Bseclass {
	  
	
	public void mytestcases() throws InterruptedException, AWTException, IOException 
	{
		Scripting s = new Scripting();
		s.Login();
	//	s.oneempolyee();
	//	s.oneexcelemp();
	s.multyemp();
		//s.editone();
		
	
		
	}
}
	  
	  
	
