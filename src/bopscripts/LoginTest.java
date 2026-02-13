package bopscripts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    public static void main(String[] args) throws InterruptedException {
        // Set up WebDriver (make sure to adjust the path to your WebDriver executable)
       // System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");
        WebDriver driver = new ChromeDriver();
        
        try {
            // Path to the Excel file
       
       
            String excelFilePath = "D:\\Src\\login.xlsx";
            
            // Read login data from Excel file
            Object[] loginData = ExcelUtils.readLoginData(excelFilePath);
            String username = (String) loginData[0];
            String password = (String) loginData[1];
            
            // Navigate to the login page
            driver.get("http://192.168.2.27:5050/");
            
            // Perform login action
            WebElement usernameField = driver.findElement(By.xpath("//input[@id='LoginId']"));
            WebElement passwordField = driver.findElement(By.xpath("//input[@id='Password']"));
            WebElement loginButton = driver.findElement(By.xpath("//button[normalize-space()='Login']"));
            
            usernameField.sendKeys(username);
            passwordField.sendKeys(password);
            loginButton.click();
            Thread.sleep(5000);
            // Additional assertions or interactions after login can go here
            
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // Close the WebDriver
            driver.quit();
        }
    }
}
