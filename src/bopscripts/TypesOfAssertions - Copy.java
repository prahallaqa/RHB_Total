
package bopscripts;




import java.io.IOException;
import java.time.Duration;

//types of assertion
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;



public class TypesOfAssertions {
	
WebDriver driver;
	
	@BeforeClass
	public void browseLaunch()
	{
		//System.setProperty("webdriver.chrome.driver", "D:\\JAR\\chromedriver4.exe");
	driver=new ChromeDriver();
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	
	}
	
	@Test
	//Login
	public void login() throws InterruptedException, IOException
	{
		String uname="satish123";
		String pwd="User@123";
		String url="http://192.168.2.27:9090/";
		
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("//input[@id='LoginId']")).sendKeys(uname);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		System.out.println("Logged In Successfully");
		Thread.sleep(9000);
	}
	
	
	
	
	
	@Test (dependsOnMethods = { "login" })
	public void auditTrail() throws Exception
	{
		//Click the link Audit Trail
		WebElement AuditTrailLink =  driver.findElement(By.xpath("//a[@href='/activityLogs']"));
		AuditTrailLink.click();
			
		//compare the text
		//assertEquals
		//
		WebElement auditrialHeading = driver.findElement(By.xpath("//h1[normalize-space()='Audit Trail']"));
        String expected = "Audi Trail";
        String actual = auditrialHeading.getText();
        System.out.println(actual);
        
        
        Assert.assertEquals(actual, expected);
        System.out.println("AssertEqual worked");
        
        Assert.assertNotEquals(actual, expected);
        System.out.println("Not worked");
        
        Assert.assertTrue(true, actual);
        
        
	}
	
	
	@Test (dependsOnMethods = { "auditTrail" })
	//Logout
	public void logout() throws InterruptedException, IOException
	{
		driver.findElement(By.xpath("//span[@class='hidden-xs']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Sign Out']")).click();
		driver.findElement(By.xpath("//button[normalize-space()='No']")).click();
	}
	
	
	@AfterClass
	 public void end() throws Exception
	 {
		Thread.sleep(8000);
		 driver.close();
		 System.out.println("end");
	 }
	
}

