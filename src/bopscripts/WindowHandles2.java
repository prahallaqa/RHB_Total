package bopscripts;

import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WindowHandles2 {

	WebDriver driver;

	@BeforeMethod
	public void browseLaunch() {
		driver = new ChromeDriver();
		String url = "https://www.w3schools.com/html/default.asp";
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}

	@Test
	// User Login
	public void toolsQA() throws InterruptedException, IOException {
		//driver.get("https://www.w3schools.com/html/default.asp");
		System.out.println("Main window" +driver.getWindowHandle());
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//a[text()='Try it Yourself »']")).click();
		System.out.println("One" +driver.getWindowHandles());
		
		

		Set<String> test4 = driver.getWindowHandles();
		Iterator<String> test5 = test4.iterator();
		String first = test5.next();
		System.out.println("Two"+first);
		Thread.sleep(5000);
		
		String second = test5.next();
		 test5.next();
		System.out.println("Three"+second);
		driver.switchTo().window(second);
		

		
		
 
	}

	@AfterMethod
	public void end() throws Exception {
		// Thread.sleep(8000);
		driver.close();
		driver.quit();
	}

}
