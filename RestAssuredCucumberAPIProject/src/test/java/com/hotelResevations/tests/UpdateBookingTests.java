package com.hotelResevations.tests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class UpdateBookingTests extends BaseTest{

    @Test
    public void bookingTest(){

        //create token
        String token = createToken();

        //create a post request and get bookingid
        int bookingId = createBookingId();

        //creat a uptade request
        Response response = given(spec)
                                    .contentType(ContentType.JSON)
                                    .header("Cookie","token =" + token)
                                    .body(bookingObject("Omer Talha","Ekiz","400",true))
                                    .when()
                                    .put("/booking/" + bookingId);

        //print response and test
        Assertions.assertEquals("Omer Talha",response.jsonPath().getJsonObject("firstname"));
        Assertions.assertEquals("Ekiz",response.jsonPath().getJsonObject("lastname"));
        Assertions.assertEquals(400,(Integer) response.jsonPath().getJsonObject("totalprice"));
        Assertions.assertEquals(true,response.jsonPath().getJsonObject("depositpaid"));

    }
}
