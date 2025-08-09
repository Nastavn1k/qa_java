import com.example.Feline;
import com.example.Lion;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class TestLion {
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
        if (exceptionMsg != null) {
            try {
                new Lion(sex);
                fail("Ожидалось исключение");
            } catch (Exception e) {
                assertEquals(exceptionMsg, e.getMessage(), "Некорректное сообщение исключения");
            }
        } else {
            Lion lion = new Lion(sex);
            assertEquals(haveMane, lion.doesHaveMane(), "Неверное значение для гривы");
        }
    }

    @Test
        public void getKittensWithoutQuantityShowOneKitty () throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Mockito.when(feline.getKittens()).thenReturn(1);
        Lion lion = new Lion(feline);
        int expected = 1;
        assertEquals(expected, lion.getKittens(), "Неверное количество львят");
        Mockito.verify(feline, Mockito.times(1)).getKittens();
    }

    @Test
    public void getFoodGivePredatorShowRation() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Mockito.when(feline.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        Lion lion = new Lion(feline);
        List<String> expected = List.of("Животные", "Птицы", "Рыба");
        assertEquals(expected, lion.getFood(), "Неверно указан рацион для хищника");
        Mockito.verify(feline, Mockito.times(1)).getFood("Хищник");
    }

}
