package api;
import config.ApiConfig;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import steps.CourierSteps;

import static steps.FakerData.firstName;
import static steps.FakerData.login;
public class CreateCourierTest {

    String login = null;
    String password = null;

    @BeforeEach
    public void setUp(){ApiConfig.setUp();
    }

    @AfterEach
    public void cleanUp(){

        if (login != null && password != null) {
            CourierSteps.cleanUpCourier(login(), password);
        }

    }

    @Test
    @DisplayName("Успешное создание курьера")
    @Description("Создание курьера с валидными login, password, firstName возвращает 201 и ok: true")
    public void createNewCourier() {
        String Login = login();
        String Password = login();

        Response response = CourierSteps.createCourier(Login, Password, firstName());
        CourierSteps.checkCourierCreated(response);

    }

    @Test
    @DisplayName("Нельзя создать второго курьера с тем же логином")
    @Description("Повторное создание курьера с тем же login возвращает 409 и сообщение о занятом логине")
    public void notCreateNewCourierIfLoginUse() {
        String login = login();
        String password = login();

        Response response = CourierSteps.createCourier(login, password, firstName());
        CourierSteps.checkCourierCreated(response);

        Response response2 = CourierSteps.createCourier(login, password, firstName());
        CourierSteps.checkLoginAlreadyUsed(response2);

    }

    @ParameterizedTest
    @MethodSource("testdata.CourierData#provideData")
    @DisplayName("Создание курьера без обязательного поля возвращает 400")
    @Description("При отсутствии login, password или firstName API возвращает 400 и сообщение о недостатке данных")
    public void fieldIsRequiredForCreateCourier(
            String login,
            String password,
            String firstName
    ) {
        Response response = CourierSteps.createCourier(login, password, firstName);
        CourierSteps.checkInsufficientData(response);
    }

}