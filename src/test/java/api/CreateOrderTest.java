package api;

import config.ApiConfig;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import steps.OrderStep;

import java.util.List;


public class CreateOrderTest {

    private Response response;


    @BeforeEach
    public void setUp() {
        ApiConfig.setUp();
    }

    @AfterEach
    public void cleanUp() {
        if (response != null) {
            OrderStep.cleanUp(response);
        }
    }

    @ParameterizedTest
    @MethodSource("testData.OrdersData#provideData")
    @DisplayName("Успешное создание заказа с валидными данными")
    @Description("Параметризованный тест: создание заказа возвращает 201 и track в ответе")
    public void fieldIsRequiredForCreateCourier(
            String firstName,
            String lastName,
            String address,
            String metroStation,
            String phone,
            Integer rentTime,
            String deliveryDate,
            String comment,
            List<String> color)

    {
        Response response = OrderStep.createOrder(firstName, lastName, address, metroStation, phone, rentTime, deliveryDate, color, comment);
        OrderStep.checkOrderCreated(response);
    }



}