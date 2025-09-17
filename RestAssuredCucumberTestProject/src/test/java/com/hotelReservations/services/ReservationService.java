package com.hotelReservations.services;

import com.hotelReservations.models.Auth;
import com.hotelReservations.models.BookingDates;
import com.hotelReservations.models.Booking;
import com.hotelReservations.models.BookingResponse;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ReservationService extends BaseTest {
    // 1) create a token
    public String generateToken(){
         Auth authBody = new Auth("admin","password123");

         Response response = given(spec)
                                    .contentType(ContentType.JSON)
                                    .when()
                                    .body(authBody)
                                    .post("/auth");
        response
                .then().statusCode(200);

         return response.jsonPath().getJsonObject("token");
    }

    // 2) create a reservation
    public BookingResponse createBooking(){
        BookingDates bookingDates = new BookingDates("2025-09-14","2025-09-17");
        Booking booking = new Booking("Mehmet Eren","Ekiz", 200, true, bookingDates, "The room where a cat is accepted");

        Response response = given(spec)
                .contentType(ContentType.JSON)
                .when()
                .body(booking)
                .post("/booking");

        response
                .then().statusCode(200);

        return response.as(BookingResponse.class);
    }

    // 3) cancel a reservation
    public void deleteReservation(String token, int bookingid){
        Response response = given(spec)
                .contentType(ContentType.JSON)
                .header("Cookie","token = " + token)
                .when()
                .delete("/booking/" + bookingid);


    }
}
