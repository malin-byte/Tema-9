package Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;

public class ProductDetailsTest {

    WebDriver driver;
    HomePage homePage;
    ProductPage productPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        homePage = new HomePage(driver);
        productPage = new ProductPage(driver);
    }

    @Test
    public void testProductDetails() throws InterruptedException {
        // 1. Deschide aplicatia
        homePage.openPage();
        Thread.sleep(2000);

        // 2. Selecteaza un produs
        homePage.clickOnProduct("Hammer");
        Thread.sleep(2000);

        // 3. Verifica numele produsului nu e gol
        String name = productPage.getProductName();
        Assert.assertFalse(name.isEmpty(), "Numele produsului este gol!");
        System.out.println("Numele produsului: " + name);

        // 4. Verifica pretul e mai mare decat 0
        double price = productPage.getProductPrice();
        Assert.assertTrue(price > 0, "Pretul produsului nu este mai mare decat 0!");
        System.out.println("Pretul produsului: " + price);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}