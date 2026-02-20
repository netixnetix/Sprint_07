package testdata;

import org.junit.jupiter.params.provider.Arguments;

import java.util.List;
import java.util.stream.Stream;

public class OrdersData {

public static Stream<Arguments> provideData() {
    return Stream.of(
            // Базовый позитивный кейс (данные из примера)
            Arguments.of(
                    "Naruto",
                    "Uchiha",
                    "Konoha, 142 apt.",
                    "4",
                    "+7 800 355 35 35",
                    5,
                    "2020-06-06",
                    "Saske, come back to Konoha",
                    List.of("BLACK")
            ),

            // Вариант без цвета
            Arguments.of(
                    "Naruto",
                    "Uchiha",
                    "Konoha, 142 apt.",
                    "4",
                    "+7 800 355 35 35",
                    5,
                    "2020-06-06",
                    "Saske, come back to Konoha",
                    List.of()
            ),

            // Вариант с кириллическими данными
            Arguments.of(
                    "Анна",
                    "Петрова",
                    "Санкт‑Петербург, Невский пр., д. 1",
                    "10",
                    "+7 911 222 33 44",
                    3,
                    "2024-12-25",
                    "Оставить у консьержа",
                    List.of("WHITE")
            ),

            // Заказ с двумя цветами
            Arguments.of(
                    "Станислав",
                    "Алибабаев",
                    "Санкт‑Петербург, Невский пр., д. 2",
                    "7",
                    "89600469090",
                    10,
                    "2025-01-15",
                    "Please call before delivery",
                    List.of("BLACK ", "GREY")
            ),

            // Короткий срок аренды (1 день)
            Arguments.of(
                    "Мария",
                    "Сидорова",
                    "Москва, ул. Ленина, д. 5",
                    "2",
                    "+7 900 111 22 33",
                    1,
                    "2024-11-01",
                    "Срочно!",
                    List.of("YELLOW")
            ),

            // Длинный комментарий
            Arguments.of(
                    "Алексей",
                    "Иванов",
                    "Екатеринбург, ул. Мира, д. 20",
                    "5",
                    "+7 922 333 44 55",
                    7,
                    "2024-10-10",
                    "Пожалуйста, доставьте между 18:00 и 20:00. Если никого не будет, оставьте у двери и позвоните на телефон.",
                    List.of("GREEN")
            ),

            // Минимальные строковые значения
            Arguments.of(
                    "A",
                    "B",
                    "C",
                    "1",
                    "+7 000 000 00 00",
                    1,
                    "2024-01-01",
                    "X",
                    List.of("BLACK")
            )
    );
}
}