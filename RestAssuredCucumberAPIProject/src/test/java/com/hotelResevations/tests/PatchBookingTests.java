package com.hotelResevations.tests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class  PatchBookingTests extends BaseTest {

    @Test
    public void partialUpdateBookingTests(){

        //createToken
        String token = createToken();

        //create a post request and get bookingid
        int bookingId = createBookingId();

        //creat a patch request
        JSONObject body = new JSONObject();
        body.put("firstname", "Omer Talha");
        body.put("lastname", "Ekiz");

        Response response = given(spec)
                .contentType(ContentType.JSON)
                .header("Cookie","token =" + token)
                .body(body.toString())
                .when()
                .patch("/booking/" + bookingId);

        //print response and test
        Assertions.assertEquals("Omer Talha",response.jsonPath().getJsonObject("firstname"));
        Assertions.assertEquals("Ekiz",response.jsonPath().getJsonObject("lastname"));
    }

}
