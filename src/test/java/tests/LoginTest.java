package tests;
import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void validLogin() {
        new LoginPage(driver).login(ConfigReader.get("username"), ConfigReader.get("password"));
        Assert.assertEquals(new InventoryPage(driver).getTitle(), "Products");
    }
    @Test
    public void invalidLogin() {
        LoginPage page = new LoginPage(driver);
        page.login("invalid_user", "wrong_password");
        Assert.assertTrue(page.getErrorMessage().contains("Username and password do not match"));
    }
    @Test
    public void emptyCredentials() {
        LoginPage page = new LoginPage(driver);
        page.login("", "");
        Assert.assertTrue(page.getErrorMessage().contains("Username is required"));
    }
}
