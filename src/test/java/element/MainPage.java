package element;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;
public class MainPage {
	
	WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "inventory_item")
    List<WebElement> inventoryItems;

    @FindBy(className = "shopping_cart_link")
    WebElement cartIcon;

    @FindBy(xpath = "//button[contains(text(),'Add to cart')]")
    List<WebElement> addToCartButtons;

    @FindBy(xpath = "//button[contains(text(),'Remove')]")
    List<WebElement> removeButtons;

    public boolean isInventoryPageLoaded() {
        return inventoryItems.size() > 0;
    }

    public void addFirstItemToCart() {
        if (!addToCartButtons.isEmpty()) {
            addToCartButtons.get(0).click();
        }
    }

    public void removeFirstItemFromCart() {
        if (!removeButtons.isEmpty()) {
            removeButtons.get(0).click();
        }
    }

    public void goToCart() {
        cartIcon.click();
    }
}