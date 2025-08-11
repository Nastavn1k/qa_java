import com.example.Feline;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
    public void getKittensWithoutQuantityShowOneKitty () {
        int expected = 1;
        assertEquals(expected, feline.getKittens(), "Количество котят должно быть 1");
    }

}
