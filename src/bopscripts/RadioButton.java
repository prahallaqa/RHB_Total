
package bopscripts;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class RadioButton {

	WebDriver driver;

	@BeforeClass
	public void browseLaunch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://practice.expandtesting.com/radio-buttons");

	}

	@Test
	// User Login
	public void login() throws InterruptedException, IOException {

		WebElement RadioButton1 = driver.findElement(By.xpath("(//input[@id='red'])[1]"));

		if (RadioButton1.isSelected())

		{
			System.out.println("Radio button is selected");

		}

		else {
			System.out.println("not selected");
		}
		RadioButton1.click();

		if (RadioButton1.isSelected())

		{
			System.out.println("Radio button is selected");

		}

		else {
			System.out.println("not selected");
		}
	}

	@AfterClass
	public void end() throws Exception {
		Thread.sleep(8000);
		driver.close();
	}

}
