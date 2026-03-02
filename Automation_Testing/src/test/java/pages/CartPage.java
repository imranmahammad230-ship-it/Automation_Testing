package pages;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

    WebDriver driver;

    @FindBy(css = ".cart_button")
    List<WebElement> removeButtons;

    @FindBy(id = "checkout")
    WebElement checkoutBtn;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void removeOneProduct() {
        removeButtons.get(0).click();
    }

    public int getCartItemCount() {
        return removeButtons.size();
    }

    public void checkout(){
        checkoutBtn.click();
    }
}