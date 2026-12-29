package stepdefinitions;
import hooks.Hooks;
import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.InventoryPage;
import utils.ConfigReader;
import org.testng.Assert;

public class LoginSteps {
    @Given("the user is on the login page")
    public void openLoginPage() { Hooks.getDriver().get(ConfigReader.get("url")); }
    @When("the user logs in with valid credentials")
    public void validLogin() {
        new LoginPage(Hooks.getDriver()).login(ConfigReader.get("username"), ConfigReader.get("password"));
    }
    @When("the user logs in with username {string} and password {string}")
    public void login(String username, String password) {
        new LoginPage(Hooks.getDriver()).login(username, password);
    }
    @Then("the products page should be displayed")
    public void verifyProducts() {
        Assert.assertEquals(new InventoryPage(Hooks.getDriver()).getTitle(), "Products");
    }
    @Then("an error message containing {string} should be displayed")
    public void verifyError(String expected) {
        Assert.assertTrue(new LoginPage(Hooks.getDriver()).getErrorMessage().contains(expected));
    }
}
