package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import utils.ExcelUtils;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDrivenLoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return ExcelUtils.getTestData(
            "/testdata/LoginData.xlsx",
            "LoginData"
        );
    }

    @Test(dataProvider = "loginData", groups = {"regression"})
    public void verifyLogin(String username,
                            String password,
                            String expectedResult) {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        if ("Success".equalsIgnoreCase(expectedResult)) {

            InventoryPage inventoryPage = new InventoryPage(driver);

            Assert.assertEquals(
                inventoryPage.getTitle(),
                "Products",
                "Login failed for user: " + username
            );

        } else if ("Failure".equalsIgnoreCase(expectedResult)) {

            String expectedError;

            if (username.isEmpty()) {
                expectedError = "Username is required";

            } else if (password.isEmpty()) {
                expectedError = "Password is required";

            } else if ("locked_out_user".equals(username)) {
                expectedError = "Sorry, this user has been locked out";

            } else {
                expectedError = "Username and password do not match";
            }

            Assert.assertTrue(
                loginPage.getErrorMessage().contains(expectedError),
                "Incorrect error message for user: " + username
            );

        } else {

            Assert.fail(
                "Invalid expected result in Excel: " + expectedResult
            );
        }
    }
}
