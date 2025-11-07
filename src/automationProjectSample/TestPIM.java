package automationProjectSample;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestPIM extends LoginTest {
	
	@Test
	public void TestPim()
	{
		wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		//click on PIM btn
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a/span"))).click();
		//verify PIM btn is clicked
		wait.until(ExpectedConditions.urlContains("pim"));
		//verify title of PIM page
		String PIMtitle=driver.getTitle();
		Assert.assertEquals(PIMtitle, "OrangeHRM","Test failed because title is different");
		//Assert.assertTrue(atitle.contains("OrangeHRM"), "Test failed because title doesn't contain OrangeHRM");

		//click on Add employee btn
		wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add Employee"))).click();
		//verify add employee btn is clicked 
		wait.until(ExpectedConditions.urlContains("addEmployee"));
		//filling details
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName"))).sendKeys("Akshaya");//enter firstname
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("middleName"))).sendKeys("S");//enter middle name
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("lastName"))).sendKeys("Santhosh");//enter last name
		WebElement empID=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input")));
		String empid=empID.getAttribute("value");//get emp id value
		System.out.println("Employee ID:"+empid);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/button[2]"))).click();//clicks save button
		System.out.println("Successfully added employee");
		
		
		
		
		
	}

}
