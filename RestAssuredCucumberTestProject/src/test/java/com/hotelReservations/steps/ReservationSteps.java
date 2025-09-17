package com.hotelReservations.steps;

import com.hotelReservations.models.BookingResponse;
import com.hotelReservations.services.ReservationService;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class ReservationSteps {

    ReservationService reservationService;
    String authKey;
    BookingResponse bookingResponse;

    @Given("user creates a new reservation")
    public void userCreatesANewReservation() {
        reservationService = new ReservationService();
    }

    @Given("user provides the information required  for hotel reservation")
    public void userProvidesTheInformationRequiredForHotelReservation() {
        authKey = reservationService.generateToken();
        System.out.println(authKey);
    }

    @When("user is creating a hotel reservation")
    public void userIsCreatingAHotelReservation() {
        bookingResponse = reservationService.createBooking();
    }

    @Then("reservation created successfully")
    public void reservationCreatedSuccessfully() {
        Assertions.assertEquals("Mehmet Eren",bookingResponse.getBooking().getFirstname());
        Assertions.assertEquals("Ekiz",bookingResponse.getBooking().getLastname());
        Assertions.assertEquals(200,bookingResponse.getBooking().getTotalprice());
    }

    @Then("the user cancels the reservation")
    public void theUserCancelsTheReservation() {
        reservationService.deleteReservation(authKey,bookingResponse.getBookingid());
    }
}
