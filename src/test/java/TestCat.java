import com.example.Cat;
import com.example.Feline;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class TestCat {

    Cat cat;

    @Mock
    Feline feline;

    @BeforeEach
    public void setUp() {
        cat = new Cat(feline);
    }

    @Test
    public void getSoundWithoutParametersShowMeow () {
        assertEquals("Мяу",  cat.getSound(), "Кот должен издавать звук 'Мяу'");
    }

    @Test
    public void getFoodWithoutParametersShowRation () throws Exception {
        Mockito.when(feline.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        assertEquals(List.of("Животные", "Птицы", "Рыба"), cat.getFood(), "Неверный рацион для кота");
        Mockito.verify(feline, Mockito.times(1)).eatMeat();
    }
}
