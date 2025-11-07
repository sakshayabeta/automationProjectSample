package automationProjectSample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class BaseClass {
	public static WebDriver driver;
	@BeforeTest
	public void launch() throws InterruptedException
	{
		System.out.println("Launching browser...");
		driver=new FirefoxDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);	
	}
	
	  @AfterSuite
	  public void close() {
	  System.out.println("Closing browser..."); 
	  driver.close(); 
	  }
	  

}
