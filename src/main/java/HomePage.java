package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends pages.BasePage {

    private final String URL = "https://practicesoftwaretesting.com/";

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openPage() {
        driver.get(URL);
    }

    public void clickOnProduct(String productName) {
        By productLocator = By.xpath("//*[@data-test='product-name'][contains(text(),'" + productName + "')]");
        click(productLocator);
    }
}