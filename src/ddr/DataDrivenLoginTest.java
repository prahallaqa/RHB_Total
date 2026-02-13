package ddr;



import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class DataDrivenLoginTest {

    public static void main(String[] args) throws IOException, InterruptedException {
        // Set up WebDriver
       // System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
        WebDriver driver = new ChromeDriver();
        LoginKeywords loginKeywords = new LoginKeywords(driver);

        // Load test data from Excel
        FileInputStream fis = new FileInputStream(new File("D:\\SELENIUM WORK SPACE 2024\\BOP\\TestData\\sign.xlsx"));
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);

        // Iterate over rows in the Excel sheet
        for (Row row : sheet) {
            // Skip header row
            if (row.getRowNum() == 0) {
                continue;
            }

            Cell urlCell = row.getCell(0);
            Cell usernameCell = row.getCell(1);
            Cell passwordCell = row.getCell(2);
            Cell expectedErrorCell = row.getCell(3);

            String url = urlCell.getStringCellValue();
            String username = usernameCell.getStringCellValue();
            String password = passwordCell.getStringCellValue();
            String expectedError = expectedErrorCell.getStringCellValue();

            // Execute login test
            loginKeywords.openUrl(url);
            loginKeywords.enterUsername(username);
            loginKeywords.enterPassword(password);
            loginKeywords.clickLogin();
          

            String actualError = loginKeywords.getErrorMessage();

            // Print or assert the result
            if (expectedError.equals(actualError))
            {
                System.out.println("username: " + username);
            } else {
                System.out.println("username: " + username + ". Expected: " + expectedError );
            }
            
            
        }

        // Close resources
        workbook.close();

        fis.close();
        loginKeywords.clickLogout();
        driver.quit();
    }
}
