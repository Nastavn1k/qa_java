import com.example.Feline;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;


public class TestFeline {

    Feline feline = new Feline();

    @Test
    public void getEatMeatPredatorShowRation() throws Exception {
        List <String> expected = List.of("Животные", "Птицы", "Рыба");
        assertEquals(expected, feline.eatMeat(), "Неверно указан рацион для хищника");
    }

    @Test
    public void getFamilyShowKitty() {
        String expected = "Кошачьи";
        assertEquals(expected, feline.getFamily(), "Неверно указано семейство");
    }

    @Test
    public void getKittensWithoutQuantityShowOneKitty () throws Exception {
        int expected = 1;
        assertEquals(expected, feline.getKittens(), "Количество котят должно быть 1");
    }

    @Test
    public void getKittensNegativeQuantityShowException() {
        try {
            feline.getKittens(-1);
            fail("Ожидалось исключение");
        } catch (Exception e) {
            assertEquals("Неверно указано количество котят", e.getMessage(), "Сообщение об ошибке, при неверной передаче количества котят некорректно");
        }
    }
}
