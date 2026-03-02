package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Base.BaseTest;

public class CheckoutPage extends BaseTest {

    // Step 1 – Your Information page
    @FindBy(id = "first-name")
    WebElement firstName;

    @FindBy(id = "last-name")
    WebElement lastName;

    @FindBy(id = "postal-code")
    WebElement postalCode;

    @FindBy(id = "continue")
    WebElement continueBtn;

    // Step 2 – Overview page
    @FindBy(id = "finish")
    WebElement finishBtn;

    public CheckoutPage() {
        PageFactory.initElements(driver, this);
    }

    public void enterDetailsAndFinish() {

        // ✅ WAIT until first name field is present
        wait.until(ExpectedConditions.visibilityOf(firstName));

        firstName.sendKeys("Imran");
        lastName.sendKeys("Khan");
        postalCode.sendKeys("500001");

        continueBtn.click();

        // ✅ WAIT for Finish button
        wait.until(ExpectedConditions.elementToBeClickable(finishBtn));
        finishBtn.click();
    }
}