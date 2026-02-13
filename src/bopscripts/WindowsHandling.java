package bopscripts;

import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WindowsHandling {

	WebDriver driver;

	@BeforeMethod
	public void browseLaunch() {
		driver = new ChromeDriver();
		String url = "https://toolsqa.com/";
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}

	@Test
	// User Login
	public void toolsQA() throws InterruptedException, IOException {
		String ParentWindow1 = driver.getWindowHandle();
		System.out.println("Window1 id= " + ParentWindow1);
		Thread.sleep(2000);

		WebElement Demosite = driver.findElement(By.xpath("/html[1]/body[1]/header[1]/nav[1]/div[1]/div[1]/div[3]/div[1]/div[1]/ul[1]/li[3]/a[1]"));
		Thread.sleep(5000);
		System.out.println("I am about to click the link :  " + Demosite.getText() + "to open Child Window1 ");
		Demosite.click();

		System.out.println("Child window1 id=" + driver.getWindowHandles());
		
		Set<String> Overall = driver.getWindowHandles();
		Iterator<String> current= Overall.iterator();
		
		String Attempt1 = current.next();
		System.out.println("Parent window1 id:" +Attempt1);
		
		System.out.println("Ur1 of parent window1 id :" + driver.getCurrentUrl());
		
		String Attempt2 = current.next();
		System.out.println("Child window1 id:" +Attempt2);		
		driver.switchTo().window(Attempt2);
		System.out.println("Ur1 of child window1 id :" + driver.getCurrentUrl());
		
		
		WebElement Training = driver.findElement(By.xpath("//img[@alt='Selenium Online Training']"));
		System.out.println("Iam about to click on the link Selenium Training ");
		Training.click();
		Thread.sleep(5000);
		
		
		//String ParentWindow2 = driver.getWindowHandle();
		System.out.println("Child window1 id=" + driver.getWindowHandles());
		
		Set<String> Overall2 = driver.getWindowHandles();
		Iterator<String> current2= Overall2.iterator();
		
		String Attempt3 = current2.next();
		System.out.println("Parent window1 id:" +Attempt3);
		
		System.out.println("Ur1 of parent window1 id :" + driver.getCurrentUrl());;
		Thread.sleep(5000);
		

		
		
		
 
	}

	@AfterMethod
	public void end() throws Exception {
		// Thread.sleep(8000);
		driver.close();
		driver.quit();
	}

}
