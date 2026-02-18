package config;
import io.restassured.RestAssured;

public class ApiConfig {

    private static final String BASE_URL = "https://qa-scooter.praktikum-services.ru/";

    public static void setUp(){
            RestAssured.baseURI = BASE_URL;
        }
    }

