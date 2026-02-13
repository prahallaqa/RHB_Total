package crossbrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CrossBrowserTest {

    @DataProvider(name = "browsers")
    public Object[][] browsers() {
        return new Object[][]{
            {"chrome"},
            {"firefox"},
            {"edge"}
        };
    }

    @Test(dataProvider = "browsers")
    public void testCrossBrowser(String browser) {
        WebDriver driver = null;

        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
			/*
			 * case "firefox": WebDriverManager.firefoxdriver().setup(); driver = new
			 * FirefoxDriver(); break;
			 */
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }

        try {
            // Navigate to a web page
            driver.get("http://192.168.2.27:5050/");

            // Perform some actions and assertions
            String pageTitle = driver.getTitle();
            System.out.println(pageTitle);
            
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
