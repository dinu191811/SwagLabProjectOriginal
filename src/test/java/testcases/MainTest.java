package testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import common.BrowserFactory;
import element.Login;
import element.MainPage;

public class MainTest {
	WebDriver driver;
    Login loginPage;
    MainPage mainPage;

    @BeforeClass
    public void setup() {
        BrowserFactory browserFactory = new BrowserFactory();
        driver = browserFactory.launchBrowser("chrome");
        loginPage = new Login(driver);
        loginPage.enterUserName("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        mainPage = new MainPage(driver);
    }

    @Test
    public void testInventoryPageLoaded() {
        assert mainPage.isInventoryPageLoaded() : "Inventory page did not load correctly.";
    }

    @Test
    public void testAddAndRemoveItem() {
        mainPage.addFirstItemToCart();
        mainPage.removeFirstItemFromCart();
    }

    @Test
    public void testNavigateToCart() {
        mainPage.addFirstItemToCart();
        mainPage.goToCart();
        assert driver.getCurrentUrl().contains("cart") : "Did not navigate to cart page.";
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}

