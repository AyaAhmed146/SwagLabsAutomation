package Tests;

import Tests.Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.LoginPage;
import utils.DataDriven;

import org.json.simple.JSONObject;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void verifySuccessfulLogin() {
        JSONObject validUser = DataDriven.jsonReader("validUser");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername(validUser.get("username").toString());
        loginPage.enterPassword(validUser.get("password").toString());
        loginPage.clickLogin();

        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory.html"),
                "User is not redirected to Inventory page.");
    }

    @Test(priority = 2)
    public void verifyInvalidLogin() {
        JSONObject invalidUser = DataDriven.jsonReader("invalidUser");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername(invalidUser.get("username").toString());
        loginPage.enterPassword(invalidUser.get("password").toString());
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"),
                "Error message mismatch for invalid login.");
    }

    @Test(priority = 3)
    public void verifyLoginWithoutPassword() {
        JSONObject noPasswordUser = DataDriven.jsonReader("noPasswordUser");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername(noPasswordUser.get("username").toString());
        loginPage.enterPassword(noPasswordUser.get("password").toString());
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.getErrorMessage().contains("Password is required"),
                "Error message mismatch for empty password.");
    }
}
