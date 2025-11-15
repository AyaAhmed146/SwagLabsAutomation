package Tests;

import Tests.Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.InventoryPage;
import Pages.LoginPage;
import utils.DataDriven;

import org.json.simple.JSONObject;

public class InventoryTest extends BaseTest {

    @Test
    public void verifyInventoryPageElements() {
        JSONObject validUser = DataDriven.jsonReader("validUser");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername(validUser.get("username").toString());
        loginPage.enterPassword(validUser.get("password").toString());
        loginPage.clickLogin();

        InventoryPage inventoryPage = new InventoryPage(driver);

        Assert.assertEquals(inventoryPage.getPageTitle(), "Products", "Page title mismatch.");
        Assert.assertTrue(inventoryPage.isCartIconDisplayed(), "Cart icon is not displayed.");
        Assert.assertEquals(inventoryPage.getInventoryItemCount(), 6, "Inventory item count mismatch.");
    }
}
