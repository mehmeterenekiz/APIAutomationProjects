package com.hotelResevations.tests;

import com.hotelResevations.models.Booking;
import com.hotelResevations.models.BookingDates;
import com.hotelResevations.models.BookingResponse;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class CreateBookingTests extends BaseTest {

    @Test
    public void createBookingTest(){

        Response response = createBooking();

        Assertions.assertEquals("Mehmet Eren", response.jsonPath().getJsonObject("booking.firstname"));
        Assertions.assertEquals("Ekiz", response.jsonPath().getJsonObject("booking.lastname"));
        Assertions.assertEquals(200, (Integer) response.jsonPath().getJsonObject("booking.totalprice"));
        Assertions.assertEquals(false, response.jsonPath().getJsonObject("booking.depositpaid"));
        Assertions.assertEquals("2025-08-09", response.jsonPath().getJsonObject("booking.bookingdates.checkin"));
        Assertions.assertEquals("2025-08-12", response.jsonPath().getJsonObject("booking.bookingdates.checkout"));
    }

    @Test
    public void createBookingWithPojo(){
        // 1) create a POJO object for request
        BookingDates bookingDates = new BookingDates("2025-09-10","2025-09-15");
        Booking booking = new Booking("Mehmet Eren", "Ekiz", 500,true, bookingDates, "the room");

        // 2) Serialization (POJO → JSON) + API call
        Response response = given(spec)
                                    .contentType(ContentType.JSON)
                                    .body(booking) // automatic POJO → JSON (this process is a serialization)
                                    .when()
                                    .post("/booking");

        // 3) Test for status code
        response
                .then()
                .statusCode(201);

        // 4) Deserialization (JSON → POJO)
        BookingResponse bookingResponse = response.as(BookingResponse.class);

        Assertions.assertEquals("Mehmet Eren", bookingResponse.getBooking().getFirstname());
        Assertions.assertEquals("Ekiz", bookingResponse.getBooking().getLastname());

    }
}
