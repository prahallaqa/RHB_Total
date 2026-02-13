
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

public class UploadFileBulkSuppresion {

	WebDriver driver;

	@BeforeClass
	public void browseLaunch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}

	@Test 
	// User Login
	public void login() throws InterruptedException, IOException {
		
		
		String uname = "satish";
		String pwd = "admin";
		String url = "http://192.168.2.27:5050";
		
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		//enter username, passsword and click on login button 
		driver.findElement(By.xpath("//input[@id='LoginId']")).sendKeys(uname);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(pwd);
		System.out.println("Ente user name:" +uname);
		System.out.println("Enter password:"+pwd);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(5000);
		
		
		
		
		
	
	}
	

	// Audit trial
	@Test(dependsOnMethods = { "login" })
	public void bulKSuppressionFileUpload() throws Exception {
		
		//Select Configurations
		driver.findElement(By.xpath("//body[1]/app-root[1]/div[1]/aside[1]/section[1]/ul[1]/li[8]/a[1]/span[2]/i[1]")).click();
		//Thread.sleep(2000);
		
		 JavascriptExecutor js = (JavascriptExecutor) driver;
			// js.executeScript("window.scrollBy(0,1200)", "");
			 js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
			 Thread.sleep(5000);
			 
		//select suppression
		driver.findElement(By.xpath("//span[normalize-space()='Suppression']")).click();
		Thread.sleep(2000);
		
		//select new suppression
		driver.findElement(By.xpath("//button[normalize-space()='New Suppression']")).click();
		Thread.sleep(2000);
		
		//select Suppression option bulk option form dropdown
		driver.findElement(By.xpath("//span[@class='mat-select-placeholder mat-select-min-line ng-tns-c65-3 ng-star-inserted']")).click();
		driver.findElement(By.xpath("//span[normalize-space()='Bulk']")).click();
		
		//select browse option to upload file
		WebElement uploadfile =  driver.findElement(By.xpath("//input[@name='file']"));
		
		
		//to select file from the path
		uploadfile.sendKeys("C:\\Users\\satish.avunoori\\Downloads\\BulkAccountSuppression.csv");
		
		Thread.sleep(5000);
		
		
		
		
		

	}

	@Test(dependsOnMethods = { "bulKSuppressionFileUpload" })
	// Logout
	public void logout() throws InterruptedException, IOException {
		driver.findElement(By.xpath("//span[@class='hidden-xs']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Sign Out']")).click();
		driver.findElement(By.xpath("//button[normalize-space()='Yes']")).click();
	}

	@AfterClass
	public void end() throws Exception {
		// Thread.sleep(8000);
		driver.close();
	}

}
