package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginpage {
	
	WebDriver driver;

	public loginpage(WebDriver driver) {
		this.driver=driver;
		// TODO Auto-generated constructor stub
	}
	
	By username = By.xpath("//input[@name='username']");
	 By password = By.xpath("//input[@name='password']");
	 By loginBtn = By.xpath("//button[@type='submit']");
	 
	 
	 
    public void login(String user,String pass) throws InterruptedException
    {
    	Thread.sleep(5000);
    	driver.findElement(username).sendKeys(user);
    	Thread.sleep(5000);
    	driver.findElement(password).sendKeys(pass);
    	Thread.sleep(5000);
    	driver.findElement(loginBtn).click();
    	Thread.sleep(5000);
    }	
	
	
	

}
