package bopscripts;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AuditModule<WebElement> {

	WebDriver driver;
	
	
	@BeforeClass
	public void browseLaunch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}

	@Test
	// User Login
	public void login() throws InterruptedException, IOException 
	{
		String uname = "satish"; 
		String pwd = "admin"; 
		String url = "http://192.168.2.27:5050/";
		
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("//input[@id='LoginId']")).sendKeys(uname);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(5000);
		}
        
		
	

	//Audit trial
	@Test(dependsOnMethods = { "login" })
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
		
		/*
		 * File downloadedFile = new File(downloadFilepath + "Audit Trail.csv"); if
		 * (downloadedFile.exists()) { System.out.println("File exists: " +
		 * downloadedFile.getAbsolutePath()); } else {
		 * System.out.println("File does not exist."); }
		 */
			/*
			 * File f = new File("C://Users//satish.avunoori//Downloads//Audit Trail1.csv");
			 * f.exists();
			 */
		
		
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
		  
		  // values of dropdown and clicking on desired one
		  
			/*
			 * List<WebElement> ele=driver.findElements(By.id("mat-select-0-panel"));
			 * for(WebElement element: ele) {
			 * 
			 * if(element.getText().equalsIgnoreCase("Activity Date")) { Thread.sleep(5000);
			 * element.click();
			 * 
			 * }
			 * 
			 * 
			 * }
			 */

		
		  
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
		 
			/*
			 * System.out.println("Expected Value: "+AccessBy1+"\nActual Value: "+Mod_val);
			 * Assert.assertEquals(AccessBy1, Mod_val);
			 */
	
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
		 
		 
			/*
			 * // WebDriverWait wait = new WebDriverWait(driver, 10);
			 * 
			 * WebDriverWait wait ;
			 * 
			 * //click next button until it get disabled boolean isButtonEnabled = true;
			 * while (isButtonEnabled) { // Locate the "Next" button WebElement nextButton =
			 * driver.findElement(By.xpath(
			 * "/html[1]/body[1]/app-root[1]/div[1]/div[2]/ng-component[1]/section[2]/div[1]/dt-pagination[1]/table[1]/tr[1]/td[5]/div[1]/button[2]/i[1]"
			 * )); // Replace with the actual locator
			 * 
			 * // Check if the button is enabled isButtonEnabled = nextButton.isEnabled();
			 * wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			 * 
			 * if (isButtonEnabled) { // Click the "Next" button nextButton.click();
			 * 
			 * // Optionally, wait for the page to load or update
			 * wait.until(ExpectedConditions.stalenessOf(nextButton)); // Wait until the
			 * button is stale } else {
			 * System.out.println("The 'Next' button is disabled. Exiting loop."); } }
			 */
	}
		 
	@Test(dependsOnMethods = { "auditTrail" })
	// Logout
	public void logout() throws InterruptedException, IOException {
		driver.findElement(By.xpath("//span[@class='hidden-xs']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Sign Out']")).click();
		driver.findElement(By.xpath("//button[normalize-space()='Yes']")).click();
	}

	@AfterClass
	public void end() throws Exception {
		//Thread.sleep(8000);
		driver.close();
		}

}
