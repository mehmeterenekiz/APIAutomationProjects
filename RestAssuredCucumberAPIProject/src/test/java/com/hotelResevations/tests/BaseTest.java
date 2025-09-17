package com.hotelResevations.tests;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;

import java.util.Arrays;

import static io.restassured.RestAssured.given;

public class BaseTest {

    RequestSpecification spec;

    @BeforeEach
    public void setup(){
        spec = new RequestSpecBuilder()
                .setBaseUri("https://restful-booker.herokuapp.com")
                .addFilters(Arrays.asList(new RequestLoggingFilter(), new ResponseLoggingFilter()))
                .build();
    }

    protected int createBookingId(){
        Response createBookingObject = createBooking();
        return createBookingObject.jsonPath().getJsonObject("bookingid");
    }

    protected Response createBooking(){
        //post call
        Response response = given(spec)
                .when()
                .contentType(ContentType.JSON)
                .body(bookingObject("Mehmet Eren","Ekiz","200",false))
                .post("/booking");

        response
                .then()
                .statusCode(200);

        return response;
    }

    protected String bookingObject(String firstName, String lastName, String totalPrice, boolean depositPaid){
        JSONObject body = new JSONObject();
        body.put("firstname", firstName);
        body.put("lastname", lastName);
        body.put("totalprice", totalPrice);
        body.put("depositpaid", depositPaid);

        JSONObject bookingDates = new JSONObject();
        bookingDates.put("checkin", "2025-08-09");
        bookingDates.put("checkout", "2025-08-12");

        body.put("bookingdates", bookingDates);
        body.put("additionalneeds", "the room that is accepted cat");

        return body.toString();
    }

    protected String createToken(){

        JSONObject body = new JSONObject();
        body.put("username", "admin");
        body.put("password", "password123");

        Response response = given(spec)
                .contentType(ContentType.JSON)
                .body(body.toString())
                .when()
                .post("/auth");

        return response.jsonPath().getJsonObject("token");
    }

}
