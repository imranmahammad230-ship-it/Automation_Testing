package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import base.BaseTest;
import org.openqa.selenium.support.ui.Select;

public class HomePage extends BaseTest {

    @FindBy(name = "fromPort")
    WebElement fromCity;

    @FindBy(name = "toPort")
    WebElement toCity;

    @FindBy(css = "input.btn.btn-primary")
    WebElement findFlightsBtn;

    public HomePage() {
        PageFactory.initElements(driver, this);
    }

    public void selectCities(String from, String to) {
        new Select(fromCity).selectByVisibleText(from);
        new Select(toCity).selectByVisibleText(to);
    }

    public void findFlights() {
        findFlightsBtn.click();
    }
}