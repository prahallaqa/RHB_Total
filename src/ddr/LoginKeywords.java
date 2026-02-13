package ddr;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginKeywords {
	

    private WebDriver driver;

    public LoginKeywords(WebDriver driver) {
        this.driver = driver;
    }

    public void openUrl(String url) {
        driver.get(url);
        driver.manage().window().maximize();
    }

    public void enterUsername(String username) {
        WebElement usernameField = driver.findElement(By.xpath("//input[@id='LoginId']"));
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passwordField = driver.findElement(By.xpath("//input[@id='Password']"));
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLogin() throws InterruptedException {
        WebElement loginButton = driver.findElement(By.xpath("//button[normalize-space()='Login']"));
        loginButton.click();
        Thread.sleep(5000);
        
    }
    
    public void clickLogout() throws InterruptedException 
    
    {
    	WebElement logout = driver.findElement(By.xpath("//span[@class='hidden-xs']"));
    	logout.click();
    	//Thread.sleep(3000);
		driver.findElement(By.xpath("//a[normalize-space()='Sign Out']")).click();
		
		driver.findElement(By.xpath("//button[normalize-space()='Yes']")).click();
		System.out.println("Logged out");
		
    }

    
    public String getErrorMessage() {
    	
    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // 10 seconds timeout

         try {
             // Check for element presence and get its text
             WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/h4[1]")));

             // If the element is present, get its text
             String text = element.getText();
             System.out.println("Oops..! Error... : " + text);
         } catch (Exception e) {
             // Handle cases where the element is not present
             System.out.println("Loggined Successfully. So, Continuing to the next step...");
             
         }
			/*
			 * WebElement errorMessage = driver.findElement(By.xpath(
			 * "/html[1]/body[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/h4[1]")); return
			 * errorMessage.getText();
			 */
		//driver.navigate().refresh();
         return null;
    }
}
