import com.example.Feline;
import com.example.Lion;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestLion {

        @Test
        public void getKittensWithoutQuantityShowOneKitty () throws Exception {
        String sexOfLion = "Самец";
        Feline feline = Mockito.mock(Feline.class);
        Mockito.when(feline.getKittens()).thenReturn(1);
        Lion lion = new Lion(sexOfLion, feline);
        int expected = 1;
        assertEquals(expected, lion.getKittens(), "Неверное количество львят");
        Mockito.verify(feline, Mockito.times(1)).getKittens();
    }

    @Test
    public void getFoodGivePredatorShowRation() throws Exception {
        String sexOfLion = "Самка";
        Feline feline = Mockito.mock(Feline.class);
        Mockito.when(feline.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        Lion lion = new Lion(sexOfLion, feline);
        List<String> expected = List.of("Животные", "Птицы", "Рыба");
        assertEquals(expected, lion.getFood(), "Неверно указан рацион для хищника");
        Mockito.verify(feline, Mockito.times(1)).getFood("Хищник");
    }

}
