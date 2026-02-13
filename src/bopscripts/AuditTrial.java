package bopscripts;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class AuditTrial {

	WebDriver driver;
	
	@Test(priority = 0)
	
		public void open() throws Exception, IOException
		{
		
		Login l1;
		l1 =  new Login();
		l1.browseLaunch();
		l1.login();

		}




	//Audit trial
	@Test (priority = 1)
	public void auditTrail() throws Exception {
		
	
		// Click the link Audit Trail
		WebElement AuditTrailLink = driver.findElement(By.xpath("//a[@href='/activityLogs']"));
		AuditTrailLink.click();

		// compare the text
		WebElement auditrialHeading = driver.findElement(By.xpath("//h1[normalize-space()='Audit Trail']"));
		String expected = "Audit Trail";
		String actual = auditrialHeading.getText();
		System.out.println(actual);

		if (expected.equals(actual)) {
			System.out.println("Text Matched");
		} else {
			System.out.println("Text Not Matched");
		}

		// check and click csv link
		WebElement csvbutton = driver.findElement(By.xpath("//button[normalize-space()='CSV']"));
		if (csvbutton.isDisplayed()) {
			csvbutton.click();
			System.out.println("Hey i clicked on the csv button");
		} else {
			System.out.println("not available");
		}
		Thread.sleep(15000);

		// select dropdown list
		WebElement dropDown = driver.findElement(By.xpath("//div[@class='mat-select-arrow-wrapper ng-tns-c65-0']"));
		  if(dropDown.isDisplayed())
		  {
			  dropDown.click();
			  System.out.println("Clicked on dropdown list");
			  
		  }
		  else
		  {
			  System.out.println("Not visible");
		  }
		  
	

		
		  
		  //CLicking on dropdown value of module
		  driver.findElement(By.xpath("//span[normalize-space()='Module']")).click();
		  Thread.sleep(8000);
		  
		 // search with module value and click
		 String Mod_val = "Auth";
		 WebElement Search, Click;
		 Search= driver.findElement(By.xpath("//input[@name='search']"));
		 Search.sendKeys(Mod_val);
		 Click = driver.findElement(By.xpath("//i[@class='fas fa-search']"));
		 Click.click();
		 Thread.sleep(7000);
		 
		 
		 //compare Search value and table module appearing the same
		 WebElement AccessBy1 = driver.findElement(By.xpath("//tbody/tr[1]/td[5]"));
		 System.out.println(AccessBy1.getText());
	
	
		 //click on view button
		 WebElement ViewBtn	=  driver.findElement(By.xpath("(//i[@title='View'])[1]"));
		 ViewBtn.click();
		 Thread.sleep(5000);
		 
		 //take screen shot
		 File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		 FileUtils.copyFile(scrFile, new File("D:\\Src\\screenshot.png"));
		 System.out.println("Your screenshot is saved");
		 
			//scroll down the page
		 JavascriptExecutor js = (JavascriptExecutor) driver;
		// js.executeScript("window.scrollBy(0,1200)", "");
		 js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		 Thread.sleep(2000);
		 		 
		 //Click close button
		 WebElement CloseBtn = driver.findElement(By.xpath("//button[normalize-space()='Close']"));
		 CloseBtn.click();
		 Thread.sleep(5000);
		 Logout l2= new Logout();

			l2.logout();
			l2.end();
	}
		 
		  
		 

		 
		
	
	

	}


