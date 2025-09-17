package com.hotelResevations.tests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;


public class DeleteBookingTests extends BaseTest {

    @Test
    public void DeleteBookingTest(){

        //create token
        String token = createToken();

        //create a post request and get bookingId
        int bookingId = createBookingId();

        //create a delete request
        Response response = given(spec)
                                    .contentType(ContentType.JSON)
                                    .header("Cookie","token =" + token)
                                    .when()
                                    .delete("/booking/" + bookingId);

        //print response and test
        response
                .then()
                .statusCode(201);
    }
}
