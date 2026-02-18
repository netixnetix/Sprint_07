package testData;
import org.junit.jupiter.params.provider.Arguments;
import java.util.stream.Stream;
import static steps.FakerData.*;
import static steps.FakerData.Pwd;

public class CourierData {

    static Stream<Arguments> provideData() {
        return Stream.of(
                Arguments.of(null, Pwd(), FirstName()),
                Arguments.of(Login(), null, FirstName()),
                Arguments.of(Login(), Pwd(), null)
        );
    }
}
