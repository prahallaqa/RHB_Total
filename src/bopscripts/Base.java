package bopscripts;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class Base {

	WebDriver driver;

	@BeforeMethod
	public void browseLaunch() throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		String uname = "satish";
		String pwd = "admin";
		String url = "http://192.168.2.27:5050";

		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		// to check whether logo is present
		WebElement logo = driver.findElement(By.cssSelector("img[src='images/logo.svg']"));
		boolean bologo = logo.isDisplayed();
		System.out.println("Backoffice logo is visible:  " + bologo);
		System.out.println("Logo is visible");

		// enter username, passsword and click on login button
		driver.findElement(By.xpath("//input[@id='LoginId']")).sendKeys(uname);
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(pwd);
		System.out.println("Ente user name:" + uname);
		System.out.println("Enter password:" + pwd);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		Thread.sleep(3000);

		// to check whether url is matched
		String actualUrl = "http://192.168.2.27:5050/home";
		String expectedUrl = driver.getCurrentUrl();
		Assert.assertEquals(expectedUrl, actualUrl);

		// to validate home page
		WebElement element = driver.findElement(By.xpath("//h1[normalize-space()='Home']"));
		if (element.getText().equals("Home"))
			System.out.println("Welcome");
		else
			System.out.println("Match Not found");
		Assert.assertEquals(element.getText(), "Home");

	}

	@AfterMethod
	// Logout
	public void logout() throws InterruptedException, IOException {
		driver.findElement(By.xpath("//span[@class='hidden-xs']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Sign Out']")).click();
		driver.findElement(By.xpath("//button[normalize-space()='Yes']")).click();
		// Thread.sleep(8000);
		driver.close();
	}

}
