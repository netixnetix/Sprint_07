package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.Courier;
import org.junit.jupiter.api.Assertions;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierSteps {

    @Step("Создать курьера")
    public static Response createCourier(String Login, String password, String firstName) {
        Courier newCourier = new Courier(Login, password, firstName);
        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .body(newCourier)
                        .when()
                        .post("/api/v1/courier");
        return response;
    }

    @Step("Войти курьером")
    public static Response loginCourier(String Login, String password) {
        String loginData = "{\"login\": \"" + Login + "\", \"password\": \"" + password + "\"}";
        Response loginResponse =
                given()
                        .contentType(ContentType.JSON)
                        .body(loginData)
                        .when()
                        .post("/api/v1/courier/login");
        return loginResponse;
    }

    @Step("Проверить успешное создание курьера (201, ok: true)")
    public static void checkCourierCreated(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(201)
                .and().body("ok", equalTo(true));
    }

    @Step("Проверить, что логин уже используется (409)")
    public static void checkLoginAlreadyUsed(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(409)
                .and().body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @Step("Проверить недостаток данных (400)")
    public static void checkInsufficientData(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(400)
                .and().body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Step("Проверить успешный вход (200, id в ответе)")
    public static void checkLoginSuccess(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(200)
                .and().body("id", notNullValue());
    }

    @Step("Проверить «Учетная запись не найдена» (404)")
    public static void checkAccountNotFound(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(404)
                .and().body("message", equalTo("Учетная запись не найдена"));
    }

    @Step("Проверить недостаток данных для входа (400)")
    public static void checkInsufficientLoginData(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(400)
                .and().body("message", equalTo("Недостаточно данных для входа"));
    }

    @Step("Произвести очистку созданного курьера")
    public static void cleanUpCourier(String login, String password){
        Response response = loginCourier(login, password);
        int id = response.then().extract().path("id");

        Assertions.assertDoesNotThrow(
                () -> {
            given()
                    .when()
                    .delete("/api/v1/courier/" + id)
                    .then()
                    .log().ifValidationFails()
                    .statusCode(200);
                },
                "Не произошло удаление ранее созданного курьера"
        );

}}
