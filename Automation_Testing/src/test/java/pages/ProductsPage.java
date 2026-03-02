package pages;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage {

    WebDriver driver;

    @FindBy(css = ".inventory_item button")
    List<WebElement> addToCartButtons;

    @FindBy(className = "shopping_cart_link")
    WebElement cartLink;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addTwoProducts() {
        addToCartButtons.get(0).click();
        addToCartButtons.get(1).click();
    }

    public void goToCart() {
        cartLink.click();
    }
}