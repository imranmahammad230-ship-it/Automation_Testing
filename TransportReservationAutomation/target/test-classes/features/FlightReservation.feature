Feature: Transportation Reservation System - Flight Booking

  Scenario: Successful flight reservation
    Given User opens the BlazeDemo reservation website
    When User selects source city as "Boston"
    And User selects destination city as "London"
    And User clicks on Find Flights
    Then Available flights should be displayed

    When User selects the lowest priced flight
    And User enters passenger details
    And User confirms the booking
    Then Booking confirmation page should be displayed