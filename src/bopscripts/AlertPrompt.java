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

public class AlertPrompt {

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
	public void promptAlert() throws InterruptedException, IOException {
		String url="https://demoqa.com/alerts";

		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebElement promptAlertClickMe;
		
		
		
		try
		{
		//simpleAlert
		promptAlertClickMe = driver.findElement(By.xpath("//button[@id='promtButton']"));
		promptAlertClickMe.click();
		
		Thread.sleep(2000);
		Alert promptAlertBtn = driver.switchTo().alert();
		promptAlertBtn.sendKeys("Hey...! Search for near by temples");
		Thread.sleep(5000);
		
		String alertText = promptAlertBtn.getText();
        System.out.println("Simple Alert Button Text: " + alertText);
        
		promptAlertBtn.accept();
		
		//promptAlertBtn.getText();
		Thread.sleep(5000);
		}
		catch(NoAlertPresentException npe)
		{
			System.err.println("Hey no alerts in this ");
		}

	}

	@AfterClass
	public void end() throws Exception {
		//Thread.sleep(8000);
		driver.close();
		System.out.println("end");
	}

}
