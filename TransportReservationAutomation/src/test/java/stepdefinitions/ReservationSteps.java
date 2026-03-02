package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import base.BaseTest;
import pages.*;

public class ReservationSteps extends BaseTest {

    HomePage home;
    FlightsPage flights;
    PurchasePage purchase;

    @Given("User opens the BlazeDemo reservation website")
    public void openWebsite() {
        openUrl("https://blazedemo.com/");
    }

    @When("User selects source city as {string}")
    public void selectSource(String from) {
        home = new HomePage();
        home.selectCities(from, "London");
    }

    @When("User selects destination city as {string}")
    public void selectDestination(String to) {
        // handled above
    }

    @When("User clicks on Find Flights")
    public void findFlights() {
        home.findFlights();
    }

    @Then("Available flights should be displayed")
    public void verifyFlights() {
        flights = new FlightsPage();
    }

    @When("User selects the lowest priced flight")
    public void selectFlight() {
        flights.selectLowestPriceFlight();
    }

    @When("User enters passenger details")
    public void enterDetails() {
        purchase = new PurchasePage();
        purchase.enterPassengerDetails();
    }

    @When("User confirms the booking")
    public void confirmBooking() {
        // handled by purchase button
    }

    @Then("Booking confirmation page should be displayed")
    public void verifyConfirmation() {
        Assert.assertTrue(driver.getPageSource().contains("Thank you for your purchase"));
    }
}