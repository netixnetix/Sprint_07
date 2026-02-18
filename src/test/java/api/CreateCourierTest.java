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

import java.util.ArrayList;
import java.util.List;

import static steps.FakerData.FirstName;
import static steps.FakerData.Login;
import static steps.FakerData.Pwd;


public class CreateCourierTest {

    private List<String> createdCouriers = new ArrayList<>();


    @BeforeEach
    public void setUp(){
        ApiConfig.setUp();
    }

    @Test
    @DisplayName("Успешное создание курьера")
    @Description("Создание курьера с валидными login, password, firstName возвращает 201 и ok: true")
    public void createNewCourier() {
        String UniqueLogin = Login();
        String UniquePWD = Login();

        Response response = CourierSteps.createCourier(UniqueLogin, UniquePWD, FirstName());
        CourierSteps.checkCourierCreated(response);
        CourierSteps.cleanUpCourier(UniqueLogin, UniquePWD);

    }

    @Test
    @DisplayName("Нельзя создать второго курьера с тем же логином")
    @Description("Повторное создание курьера с тем же login возвращает 409 и сообщение о занятом логине")
    public void notCreateNewCourierIfLoginUse() {
        String notUniqueLogin = Login();
        String notUniquePWD = Login();

        Response response = CourierSteps.createCourier(notUniqueLogin, notUniquePWD, FirstName());
        CourierSteps.checkCourierCreated(response);

        Response response2 = CourierSteps.createCourier(notUniqueLogin, notUniquePWD, FirstName());
        CourierSteps.checkLoginAlreadyUsed(response2);

        CourierSteps.cleanUpCourier(notUniqueLogin, notUniquePWD);

    }

    @ParameterizedTest
    @MethodSource("testData.CourierData#provideData")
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