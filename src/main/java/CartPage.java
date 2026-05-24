package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends pages.BasePage {

    private final String CART_URL = "https://practicesoftwaretesting.com/#/cart";

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void openCart() {
        driver.get(CART_URL);
    }

    public boolean isProductInCart(String productName) {
        By productLocator = By.xpath("//*[contains(text(),'" + productName + "')]");
        try {
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions
                    .presenceOfElementLocated(productLocator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}