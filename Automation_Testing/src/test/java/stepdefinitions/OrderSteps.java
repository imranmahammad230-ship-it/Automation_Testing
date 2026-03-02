package stepdefinitions;

import Base.BaseTest;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.*;

public class OrderSteps extends BaseTest {

    LoginPage login;
    ProductsPage products;
    CartPage cart;
    CheckoutPage checkout;

    @Given("User launches the Sauce Demo website")
    public void launchSite() {
        launchUrl("https://www.saucedemo.com/");
    }

    @When("User logs in with valid credentials")
    public void loginUser() {
        login = new LoginPage(driver);
        login.login();
    }

    @When("User adds two products to the cart")
    public void addTwoProducts() {
        products = new ProductsPage(driver);
        products.addTwoProducts();
    }

    @When("User navigates to cart page")
    public void goToCart() {
        products.goToCart();
    }

    @When("User removes one product from cart")
    public void removeOneProduct() {
        cart = new CartPage(driver);
        cart.removeOneProduct();
    }

    @Then("Cart should be updated dynamically")
    public void verifyCart() {
        Assert.assertEquals(cart.getCartItemCount(), 1);
    }

    @When("User proceeds to checkout")
    public void checkout() {
        cart.checkout();
    }

    @When("User enters shipping details")
    public void shipping() {
        checkout = new CheckoutPage();
        checkout.enterDetailsAndFinish();
    }

    @When("User places the order")
    public void placeOrder() {
        // already done in checkout
    }

    @Then("Order confirmation message should be displayed")
    public void verifyOrder() {
        Assert.assertTrue(driver.getPageSource().contains("THANK YOU FOR YOUR ORDER"));
    }
}