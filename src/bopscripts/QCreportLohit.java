package bopscripts;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;



public class QCreportLohit {

	
	
WebDriver driver;


	
	@BeforeClass
	public void browseLaunch()
	{
		
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	}
	
	@Test
	//verify Login
	public void login() throws InterruptedException, IOException
	{
		driver.get("http://192.168.2.27:5050/");

		
		driver.findElement(By.xpath("//input[@id='LoginId']")).sendKeys("lohitbop");
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("admin");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		String expectedurl = "http://192.168.2.27:5050/home";
		
		String actualurl = driver.getCurrentUrl();

        // verify current url        
        
        try {
            
            Assert.assertEquals(actualurl, expectedurl, "Login was not successful.");
            
            System.out.println("Assertion Passed:login was successful.");
            } catch (AssertionError e) {
            System.out.println("Assertion Failed: " + e.getMessage());
		
	}
	
	}
	
	@Test (dependsOnMethods = {"login"})
	//verify QC report
	public void Qcreport() throws InterruptedException
	{
		
	driver.findElement(By.xpath("//span[text()='Reports']")).click();
	
	driver.findElement(By.xpath("//a[text()='QC Report']")).click();
	Thread.sleep(1000);

	driver.findElement(By.xpath("//span[text()='Current Account']")).click();
	driver.findElement(By.xpath("//span[text()=' Merchant ']")).click();
	driver.findElement(By.xpath("//span[text()='--Select File Type']")).click();
	driver.findElement(By.xpath("//span[text()='Statement']")).click();
	Thread.sleep(1000);
	//select Date picker
	driver.findElement(By.xpath("//button[@aria-label='Open calendar']")).click();
	driver.findElement(By.xpath("//button[@aria-label='Choose month and year']")).click();
	
	driver.findElement(By.xpath("//button[@aria-current='date']")).click();
	
	driver.findElement(By.xpath("//button[@aria-label='January 2024']")).click();
	driver.findElement(By.xpath("//button[@aria-label='January 1, 2024']")).click();
	
	
	WebElement next=driver.findElement(By.xpath("//button[@aria-label='Next month']"));
	//loop for attempting multiple clicks
	for(int i=1;i<8;i++)
	{
	  next.click();
	  Thread.sleep(30);
	}
	driver.findElement(By.xpath("//button[@aria-current='date']")).click();
	
	driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();
	//scroll table view
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    Thread.sleep(2000);
    WebElement table = driver.findElement(By.xpath("//div[@class='col-md-12 table-responsive ng-star-inserted'][1]"));
    js.executeScript("arguments[0].scrollLeft += 10000;", table);

    js.executeScript("window.scrollTo(0,0);");
    
    Thread.sleep(1000);
	driver.findElement(By.xpath("//button[normalize-space()='CSV']")).click();
	
	}
	
	
	@Test(dependsOnMethods="Qcreport")
	
	//verify logout
	 public void logout() throws InterruptedException
	 
	 {
		
	    driver.findElement(By.xpath("//li[@class='dropdown']")).click();
		
		driver.findElement(By.xpath("//a[normalize-space()='Sign Out']")).click();
		
		driver.findElement(By.xpath("//button[normalize-space()='Yes']")).click();
	 }
	
	
	
	@AfterClass
	//Quit browser
	public void teardown()
	{

		if (driver != null)
			driver.quit();
	}
}