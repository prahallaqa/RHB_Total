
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

public class AlertSimple {

	WebDriver driver;

	@BeforeClass
	public void browseLaunch() {
		// System.setProperty("webdriver.chrome.driver", "D:\\JAR\\chromedriver4.exe");
		driver = new ChromeDriver();

		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	}

	@Test
	// Login
	public void simpleAlert() throws InterruptedException, IOException {
		String url="https://demoqa.com/alerts";

		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebElement promptAlertClickMe ;
		
		try
		{
		//simpleAlert
		promptAlertClickMe = driver.findElement(By.xpath("//button[@id='alertButton']"));
		promptAlertClickMe.click();
		
		Alert simpleAlertBtn = driver.switchTo().alert();
		String alertText = simpleAlertBtn.getText();
        System.out.println("Simple Alert Button Text: " + alertText);
		simpleAlertBtn.accept();
		
		//simpleAlertBtn.getText();
		Thread.sleep(5000);
		}
		catch(NoAlertPresentException npe)
		{
			System.err.println("Hey no alerts in this ");
		}
		/*
		 * //timeAlert timeAlertClickMe =
		 * driver.findElement(By.xpath("//button[@id='timerAlertButton']"));
		 * timeAlertClickMe.click(); Alert timeAlertBtn = driver.switchTo().alert();
		 * timeAlertBtn.accept();
		 * 
		 * 
		 * 
		 * 
		 * Alert timeAlertBtn =
		 */

	}



	@AfterClass
	public void end() throws Exception {
		//Thread.sleep(8000);
		driver.close();
		System.out.println("end");
	}

}
