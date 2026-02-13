package bopscripts;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BrowserLaunch {


WebDriver driver;

@Test
public void Launch() {
	// System.setProperty("webdriver.chrome.driver", "D:\\JAR\\chromedriver4.exe");
	driver = new ChromeDriver();

	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

}

}