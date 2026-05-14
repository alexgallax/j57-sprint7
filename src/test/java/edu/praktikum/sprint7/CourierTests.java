package edu.praktikum.sprint7;

import edu.praktikum.sprint7.clients.CourierApiClient;
import edu.praktikum.sprint7.models.Courier;
import edu.praktikum.sprint7.models.CourierLoginResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static edu.praktikum.sprint7.generator.CourierGenerator.randomCourier;
import static edu.praktikum.sprint7.models.CourierCreds.fromCourier;
import static org.apache.http.HttpStatus.SC_CREATED;
import static org.apache.http.HttpStatus.SC_OK;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CourierTests {

    private final CourierApiClient courierApiClient = new CourierApiClient();

    private String id;

    @Test
    public void createCourierTest() {
        Courier courier = randomCourier();
        Response created =  courierApiClient.createCourier(courier);

        assertEquals(SC_CREATED, created.statusCode(), "Статус-код некорректен");

        Response login = courierApiClient.loginCourier(fromCourier(courier));
        id = login.as(CourierLoginResponse.class).getId();

        assertEquals(SC_OK, login.statusCode(), "Статус-код некорректен");
    }

    @AfterEach
    public void tearDown() {
        courierApiClient.deleteCourier(id);
    }
}
