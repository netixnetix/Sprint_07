package steps;
import com.github.javafaker.Faker;

public class FakerData {
    private static final Faker faker = new Faker();

    public static String login() {
        return faker.name().username();
    }

    public static String firstName() {
        return faker.regexify("[А-Яа-я]{4,15}");
    }

    public static String pwd() {
        return faker.internet().password(8, 16, true, true, true);
    }

}
