package com.hotelResevations.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;


public class GetBookingByIdTests extends BaseTest {

    @Test
    public void Responses(){

        //create a post request and get bookingid
        int bookingId = createBookingId();

        Response response = given(spec)
                .when()
                .get("/booking/"+ bookingId);


        String firstName = response.jsonPath().getJsonObject("firstname");
        String lastName = response.jsonPath().getJsonObject("lastname");
        int totalPrice = response.jsonPath().getJsonObject("totalprice");

        Assertions.assertEquals("Mehmet Eren", firstName);
        Assertions.assertEquals("Ekiz", lastName);
        Assertions.assertEquals(200, totalPrice);
    }
}
