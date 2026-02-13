package bopscripts;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AlertConfirmation {

	WebDriver driver;

	@BeforeClass
	public void browseLaunch() {
		// System.setProperty("webdriver.chrome.driver", "D:\\JAR\\chromedriver4.exe");
		driver = new ChromeDriver();// to open the browser this function helps

		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//just adding this line to the program
	}

	@Test
	// Login
	public void alertConfirm() throws InterruptedException, IOException {
		String url="https://demoqa.com/alerts";

		driver.get(url); // to open the browser with respective url
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebElement confirmClickMe;
		
		try
		{
		//simpleAlert
		confirmClickMe = driver.findElement(By.xpath("//button[@id='confirmButton']"));
		confirmClickMe.click();
		
		Thread.sleep(2000);
		Alert confirmAlertBtn = driver.switchTo().alert(); //alert addedff
		
		
		
		String alertText = confirmAlertBtn.getText();
        System.out.println("Simple Alert Button Text: " + alertText);
                
        confirmAlertBtn.dismiss();
        Thread.sleep(5000);
		}
		
		catch(NoAlertPresentException npe)
		{
			System.err.println("Hey no alerts in this ");
		}

	}

	@AfterClass
	public void end() throws Exception {
		driver.close();
		System.out.println("end");
	}

}
