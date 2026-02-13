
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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DivisionCodes {

	WebDriver driver;

	@BeforeClass
	public void browseLaunch() {
		// System.setProperty("webdriver.chrome.driver", "D:\\JAR\\chromedriver4.exe");
		driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}

	@Test
	// User Login
	public void login() throws InterruptedException, IOException {
		String uname = "satish"; //username
		String pwd = "admin";
		String url = "http://192.168.2.27:5050/";

		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("//input[@id='LoginId']")).sendKeys(uname);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		System.out.println("Logged In Successfully");
		Thread.sleep(5000);
	}

	//Audit trial
	@Test(dependsOnMethods = { "login" })
	public void auditTrail() throws Exception {

		
		driver.findElement(By.xpath("//span[text()='Configurations']")).click();
		Thread.sleep(5000);		
		
		 JavascriptExecutor js = (JavascriptExecutor) driver;
		// js.executeScript("window.scrollBy(0,1200)", "");
		 js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		 Thread.sleep(2000);
		 
		driver.findElement(By.xpath("//span[text()='Division Codes']")).click();
		
		js.executeScript("window.scrollTo(0, 0);");
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[@class='btn btn-sm btn-info ng-star-inserted']")).click();
		driver.findElement(By.xpath("//input[@name='code']")).sendKeys("a");
		
		driver.findElement(By.xpath("//input[@name='description']")).sendKeys("prahalla");
		driver.findElement(By.xpath("//button[text()='Save']")).click();
		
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
		Thread.sleep(8000);
		driver.close();
		System.out.println("end");
	}

}
