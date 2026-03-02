package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import base.BaseTest;

public class PurchasePage extends BaseTest {

    @FindBy(id = "inputName")
    WebElement name;

    @FindBy(id = "address")
    WebElement address;

    @FindBy(id = "city")
    WebElement city;

    @FindBy(id = "creditCardNumber")
    WebElement cardNumber;

    @FindBy(css ="input.btn.btn-primary")
    WebElement purchaseBtn;

    public PurchasePage() {
        PageFactory.initElements(driver, this);
    }

    public void enterPassengerDetails() {
        name.sendKeys("Imran");
        address.sendKeys("Hyderabad");
        city.sendKeys("Hyderabad");
        cardNumber.sendKeys("4111111111111111");
        purchaseBtn.click();
    }
}