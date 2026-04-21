package tests;


import org.testng.Assert;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import baseclass.Baseclass;
import pages.loginpage;


public class testlogin extends Baseclass{
	
	
	@Test
	    public void verifylogin() throws InterruptedException
		{
			
			
			loginpage login=new loginpage(driver);
			
			login.login("Admin","admin123");
			
			Thread.sleep(1000);
			
			/*
			 * String actualUrl = driver.getCurrentUrl(); String expectedUrl =
			 * "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
			 */
         	Assert.assertEquals(driver.getTitle(), "OrangeHRM"); 
			System.out.println("The Value of Title " + driver.getTitle()); 
		}

}
