package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.*;


import models.Orders;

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
                .statusCode(SC_CREATED)
                .and().body("track", instanceOf(Number.class));
    }

    @Step("Получить список заказов GET /api/v1/orders")
    public static Response getOrdersList() {
        return given()
                .contentType(ContentType.JSON)
                .when()
                .get("/api/v1/orders");
    }

    @Step("Проверить, что ответ содержит orders, pageInfo и availableStations")
    public static void checkOrdersListResponse(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(SC_OK)
                .body("orders", notNullValue())
                .body("pageInfo", notNullValue())
                .body("availableStations", notNullValue());
    }

    /** Извлекает track из ответа создания заказа (API может вернуть Integer или Long). */
    public static long extractTrack(Response response) {
        return ((Number) response.path("track")).longValue();
    }

    @Step("Получить заказ по трекинговому номеру GET /api/v1/orders/track?t={track}")
    public static Response getOrderByTrack(long track) {
        return given()
                .contentType(ContentType.JSON)
                .queryParam("t", track)
                .when()
                .get("/api/v1/orders/track");
    }

    @Step("Проверить, что заказ по track совпадает с данными создания")
    public static void checkOrderByTrackMatchCreationData(
            Response response,
            String firstName,
            String lastName,
            String address,
            String metroStation,
            String phone,
            Integer rentTime,
            String deliveryDate,
            List<String> color,
            String comment) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(SC_OK)
                .body("order", notNullValue())
                .body("order.firstName", equalTo(firstName))
                .body("order.lastName", equalTo(lastName))
                .body("order.address", equalTo(address))
                .body("order.metroStation", equalTo(metroStation))
                .body("order.phone", equalTo(phone))
                .body("order.rentTime", equalTo(rentTime))
                .body("order.deliveryDate", containsString(deliveryDate))
                .body("order.color", equalTo(color))
                .body("order.comment", equalTo(comment));
    }

}
