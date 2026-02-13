package just;
import org.testng.annotations.Test;

public class LoginBackOffice extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = DataProviderClass.class)
    public void testLogin(String username, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        // Add assertions or further test logic here
        // For example:
        // Assert.assertTrue(driver.getTitle().contains("Welcome"));
    }
}
