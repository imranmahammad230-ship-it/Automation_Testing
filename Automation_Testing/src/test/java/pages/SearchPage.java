package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchPage {

    WebDriver driver;

    By searchBox = By.id("small-searchterms");
    By searchButton = By.xpath("//input[@value='Search']");
    By products = By.cssSelector(".product-item");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchProduct(String product) {
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchButton).click();
    }

    public void addFirstTwoProducts() {
        List<WebElement> productList = driver.findElements(products);

        for (int i = 0; i < 2; i++) {
            productList.get(i).findElement(By.tagName("a")).click();
            driver.findElement(By.id("add-to-cart-button-31")).click();
            driver.navigate().back();
        }
    }
}