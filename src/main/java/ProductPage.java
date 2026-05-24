package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends pages.BasePage {

    private final By productName = By.xpath("//h1[@data-test='product-name']");
    private final By productPrice = By.xpath("//*[@data-test='unit-price']");
    private final By addToCartButton = By.xpath("//button[@data-test='add-to-cart']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getText(productName);
    }

    public double getProductPrice() {
        String priceText = getText(productPrice);
        priceText = priceText.replace("$", "").trim();
        return Double.parseDouble(priceText);
    }

    public void addToCart() {
        click(addToCartButton);
    }
}