import com.example.Feline;
import com.example.Lion;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.ParameterizedTest;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class TestParameterizedLion {

    public static Object[][] getData() {
        return new Object[][] {
                {"Самец", true, null},
                {"Самка", false, null},
                {"Неопределенно", null, "Используйте допустимые значения пола животного - самец или самка"}
        };
    }

    @ParameterizedTest
    @MethodSource("getData")
    public void lionGiveSexShowInformationAboutMane (String sex, Boolean haveMane, String exceptionMsg) throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        if (exceptionMsg != null) {
            try {
                new Lion(sex, feline);
                fail("Ожидалось исключение");
            } catch (Exception e) {
                assertEquals(exceptionMsg, e.getMessage(), "Некорректное сообщение исключения");
            }
        } else {
            Lion lion = new Lion(sex, feline);
            assertEquals(haveMane, lion.doesHaveMane(), "Неверное значение для гривы");
        }
    }

}
