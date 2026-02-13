package bopscripts;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;


public class LoginOpen {
WebDriver driver;
BrowserLaunch l = new BrowserLaunch();


@Test
// User Login
public void login() throws InterruptedException, IOException {
	
	l.Launch();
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
}