package pages;

import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import base.BaseTest;

public class FlightsPage extends BaseTest {

    @FindBy(css = "table tbody tr")
    List<WebElement> flights;

    public FlightsPage() {
        PageFactory.initElements(driver, this);
    }

    public void selectLowestPriceFlight() {

        double lowestPrice = Double.MAX_VALUE;
        WebElement lowestPriceButton = null;

        for (WebElement flight : flights) {

            // ✅ PRICE COLUMN (6th td)
            String priceText = flight.findElement(By.xpath("td[6]"))
                                     .getText()
                                     .replace("$", "")
                                     .trim();

            double price = Double.parseDouble(priceText);

            if (price < lowestPrice) {
                lowestPrice = price;

                // ✅ BUTTON IS IN FIRST COLUMN
                lowestPriceButton = flight.findElement(By.xpath("td[1]/input"));
            }
        }

        // ✅ SAFETY CHECK
        if (lowestPriceButton == null) {
            throw new RuntimeException("No flight select button found");
        }

        lowestPriceButton.click();
    }
}