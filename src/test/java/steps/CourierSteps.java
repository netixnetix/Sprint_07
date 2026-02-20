package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.Courier;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;

import static io.restassured.RestAssured.given;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierSteps {


    @Step("Создать курьера")
    public static Response createCourier(String login, String password, String firstName) {
        Courier newCourier = new Courier(login, password, firstName);
        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .body(newCourier)
                        .when()
                        .post("/api/v1/courier");
        return response;

    }

    @Step("Войти курьером")
    public static Response loginCourier(String login, String password) {
        Courier loginRequest = new Courier(login, password);
        Response loginResponse =
                given()
                        .contentType(ContentType.JSON)
                        .body(loginRequest)
                        .when()
                        .post("/api/v1/courier/login");
        return loginResponse;
    }

    @Step("Проверить успешное создание курьера (201, ok: true)")
    public static void checkCourierCreated(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(SC_CREATED)
                .and().body("ok", equalTo(true));
    }

    @Step("Проверить, что логин уже используется (409)")
    public static void checkLoginAlreadyUsed(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(SC_CONFLICT)
                .and().body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @Step("Проверить недостаток данных (400)")
    public static void checkInsufficientData(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(SC_BAD_REQUEST)
                .and().body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Step("Проверить успешный вход (200, id в ответе)")
    public static void checkLoginSuccess(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(SC_OK)
                .and().body("id", notNullValue());
    }

    @Step("Проверить «Учетная запись не найдена» (404)")
    public static void checkAccountNotFound(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(SC_NOT_FOUND)
                .and().body("message", equalTo("Учетная запись не найдена"));
    }

    @Step("Проверить недостаток данных для входа (400)")
    public static void checkInsufficientLoginData(Response response) {
        response.then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(SC_BAD_REQUEST)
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
                    .statusCode(SC_OK);
                },
                "Не произошло удаление ранее созданного курьера"
        );

}}
