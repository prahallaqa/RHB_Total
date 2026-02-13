package bopscripts;



import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Btnnext {

	WebDriver driver;

	@BeforeClass
	public void browseLaunch() {
		// System.setProperty("webdriver.chrome.driver", "D:\\JAR\\chromedriver4.exe");
		driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}

	@Test
	// Login
	public void login() throws InterruptedException, IOException {
		String uname = "Shankar";
		String pwd = "User@123";
		String url = "http://192.168.2.27:9091/";

		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("//input[@id='LoginId']")).sendKeys(uname);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		System.out.println("Logged In Successfully");
		Thread.sleep(10000);
	}

	@Test(dependsOnMethods = { "login" })
	public void btnNext() throws Exception {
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
		Thread.sleep(2000);

/*		 WebDriverWait wait ;

	//click next button until it get disabled
		 boolean isButtonEnabled = true;
		 while (isButtonEnabled) {
             // Locate the "Next" button
             WebElement nextButton = driver.findElement(By.xpath("/html[1]/body[1]/app-root[1]/div[1]/div[2]/ng-component[1]/section[2]/div[1]/dt-pagination[1]/table[1]/tr[1]/td[5]/div[1]/button[2]/i[1]")); // Replace with the actual locator

             // Check if the button is enabled
             isButtonEnabled = nextButton.isEnabled();
             	wait = new WebDriverWait(driver, Duration.ofSeconds(15));
             	
             if (isButtonEnabled) {
                 // Click the "Next" button
                 nextButton.click();

                 // Optionally, wait for the page to load or update
                 wait.until(ExpectedConditions.stalenessOf(nextButton)); // Wait until the button is stale
            
             }
             else {
                 System.out.println("The 'Next' button is disabled. Exiting loop.");
             }
         }

	}
		 
		  */
		
		
		try {
            // Navigate to the target URL
             // Replace with your URL

            // Initialize WebDriverWait
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Adjust timeout as needed

            boolean isButtonClickable = true;

            while (isButtonClickable) {
                try {
                    // Locate the "Next" button
                    WebElement nextButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html[1]/body[1]/app-root[1]/div[1]/div[2]/ng-component[1]/section[2]/div[1]/dt-pagination[1]/table[1]/tr[1]/td[5]/div[1]/button[2]/i[1]"))); // Replace with the actual locator

                    // Click the "Next" button
                    nextButton.click();

                    // Optional: Wait for the page to update or any specific condition
                    wait.until(ExpectedConditions.stalenessOf(nextButton)); // Wait until the button is stale
                } catch (Exception e) {
                    // If there's an exception (e.g., button is no longer clickable), break the loop
                    isButtonClickable = false;
                    System.out.println("The 'Next' button is no longer clickable or an error occurred.");
                }
            }
        } finally {
        	System.out.println("nothing possible");
        }
		
        }
		 

		 
		
	
	

	@Test(dependsOnMethods = { "btnNext" })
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
