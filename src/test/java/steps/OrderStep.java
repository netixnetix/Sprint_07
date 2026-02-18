package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.instanceOf;

import models.Orders;
import org.junit.jupiter.api.Assertions;

import java.util.List;

public class OrderStep {

    @Step("Создать заказ")
    public static Response createOrder(String firstName, String lastName, String address, String metroStation, String phone, Integer rentTime, String deliveryDate, List<String> color, String comment) {
        Orders newOrders = new Orders(firstName, lastName, address, metroStation, phone, rentTime, deliveryDate, color, comment);
        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .body(newOrders)
                        .when()
                        .post("/api/v1/orders");
        return response;
    }

    @Step("Проверить, что заказ создан (201, в ответе track)")
    public static void checkOrderCreated(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(201)
                .and().body("track", instanceOf(Integer.class));
    }

    @Step("Произвести отмену заказа")
    public static void cleanUp(Response response) {
        int track = response.then().extract().path("track");
        String cancelData = "{\"track\": \"" + track + "\"}";
        Assertions.assertDoesNotThrow(
                () -> {
                    given()
                            .contentType(ContentType.JSON)
                            .body(cancelData)
                            .when()
                            .put("/api/v1/orders/cancel")
                            .then()
                            .log().ifValidationFails()
                            .statusCode(200);
                },
                "Не произошло удаление ранее созданного заказа"
        );
    }
}
