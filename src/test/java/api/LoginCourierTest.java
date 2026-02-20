package api;
import config.ApiConfig;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import steps.CourierSteps;
import static steps.FakerData.firstName;
import static steps.FakerData.login;
import static steps.FakerData.pwd;


public class LoginCourierTest {
    String login = null;
    String password = null;
    String firstName = null;

    @BeforeEach
    public void setUp() {
        ApiConfig.setUp();
        login = login();
        password = pwd();
        firstName = firstName();
    }

    @AfterEach
    public void cleanUp() {
        CourierSteps.cleanUpCourier(login, password);

    }

    @Test
    @DisplayName("Успешный вход курьера с валидными данными")
    @Description("После создания курьера вход по login и password возвращает 200 и id")
    public void courierLoginUsingValidData() {

        Response response = CourierSteps.createCourier(login, password, firstName);
        CourierSteps.checkCourierCreated(response);

        Response responseLogin = CourierSteps.loginCourier(login, password);
        CourierSteps.checkLoginSuccess(responseLogin);
    }

    @Test
    @DisplayName("Вход с неверным паролем возвращает 404")
    @Description("Вход с правильным login и неверным password возвращает 404 и сообщение «Учетная запись не найдена»")
    public void courierNotLoginUsingIncorrectPassword() {

        Response response = CourierSteps.createCourier(login, password, firstName);
        CourierSteps.checkCourierCreated(response);

        Response responseLogin = CourierSteps.loginCourier(login, password + "1");
        CourierSteps.checkAccountNotFound(responseLogin);
    }

    @Test
    @DisplayName("Вход с неверным логином возвращает 404")
    @Description("Вход с неверным login возвращает 404 и сообщение «Учетная запись не найдена»")
    public void courierNotLoginUsingIncorrectLogin() {

        Response response = CourierSteps.createCourier(login, password, firstName);
        CourierSteps.checkCourierCreated(response);

        Response responseLogin = CourierSteps.loginCourier(login + " ", password);
        CourierSteps.checkAccountNotFound(responseLogin);
    }

    @Test
    @DisplayName("Вход с паролем в другом регистре возвращает 404")
    @Description("Вход с login и password в верхнем регистре возвращает 404 (пароль чувствителен к регистру)")
    public void courierNotLoginUsingCapitalizedPassword() {

        Response response = CourierSteps.createCourier(login, password, firstName);
        CourierSteps.checkCourierCreated(response);

        Response responseLogin = CourierSteps.loginCourier(login, password.toUpperCase());
        CourierSteps.checkAccountNotFound(responseLogin);
    }

    @Test
    @DisplayName("Вход без пароля возвращает 400")
    @Description("Вход без поля password возвращает 400 и сообщение «Недостаточно данных для входа»")
    public void fieldPasswordIsRequiredForLoginCourier() {

        Response response = CourierSteps.createCourier(login, password, firstName);
        CourierSteps.checkCourierCreated(response);

        Response responseLogin = CourierSteps.loginCourier(login, null);
        CourierSteps.checkInsufficientLoginData(responseLogin);
    }

}
