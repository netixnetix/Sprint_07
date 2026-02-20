package testdata;
import org.junit.jupiter.params.provider.Arguments;
import java.util.stream.Stream;
import static steps.FakerData.*;
import static steps.FakerData.pwd;

public class CourierData {

    static Stream<Arguments> provideData() {
        return Stream.of(
                Arguments.of(null, pwd(), firstName()),
                Arguments.of(login(), null, firstName()),
                Arguments.of(login(), pwd(), null)
        );
    }
}
