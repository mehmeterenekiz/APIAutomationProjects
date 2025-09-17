package com.hotelResevations.tests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;


public class GetAllBookingTests extends BaseTest{

    @Test
    public void getAll(){
        given(spec)
                .when()
                .get("/booking")
                .then()
                .statusCode(200);
    }

    @Test
    public void getBookingsWithFirstnameFilterTest(){

        //create reservation
        int bookingId = createBookingId();

        //add a query parameter
        spec.queryParam("firstname","Mehmet Eren");
        spec.queryParam("lastname","Ekiz");

        //create a post request
        Response response = given(spec)
                                        .contentType(ContentType.JSON)
                                        .when()
                                        .get("/booking");

        response
                .then()
                .statusCode(200);

        List<Integer> list = response.jsonPath().getList("bookingid");
        Assertions.assertTrue(list.contains(bookingId));
    }
}
