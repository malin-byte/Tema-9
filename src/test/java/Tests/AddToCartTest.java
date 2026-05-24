package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;

public class AddToCartTest {

    WebDriver driver;
    HomePage homePage;
    ProductPage productPage;
    CartPage cartPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        homePage = new HomePage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
    }

    @Test
    public void testAddProductToCart() throws InterruptedException {
        // 1. Deschide aplicatia
        homePage.openPage();
        Thread.sleep(2000);

        // 2. Selecteaza produsul Hammer
        homePage.clickOnProduct("Hammer");
        Thread.sleep(2000);

        // 3. Salveaza numele produsului
        String name = productPage.getProductName();
        System.out.println("Produs selectat: " + name);

        // 4. Adauga in cos
        productPage.addToCart();
        Thread.sleep(2000);

        // 5. Deschide cosul
        cartPage.openCart();
        Thread.sleep(2000);

        // 6. Verifica ca produsul e in cos
        Assert.assertTrue(cartPage.isProductInCart(name),
                "Produsul nu apare in cos!");
        System.out.println("Produsul " + name + " este in cos!");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}