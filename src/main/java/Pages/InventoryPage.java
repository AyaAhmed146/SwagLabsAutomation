package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class InventoryPage {

    private WebDriver driver;

    private By pageTitle = By.className("title");
    private By cartIcon = By.id("shopping_cart_container");
    private By inventoryItems = By.className("inventory_item");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public boolean isCartIconDisplayed() {
        return driver.findElement(cartIcon).isDisplayed();
    }

    public int getInventoryItemCount() {
        List<?> items = driver.findElements(inventoryItems);
        return items.size();
    }
}
