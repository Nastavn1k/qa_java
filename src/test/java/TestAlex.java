import com.example.Alex;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestAlex {

    Alex alex;

    @BeforeEach
    public void data() throws Exception {
        alex = new Alex();
    }

    @Test
    public void alexGiveSexShowMane() {
        assertTrue(alex.doesHaveMane(), "У Алекса должна быть грива");
    }

    @Test
    public void getFriendsWithoutParametersShowThem() {
        assertEquals(List.of("Марти", "Глория", "Мелман"), alex.getFriends(), "Список друзей указан неверно");
    }

    @Test
    public void getPlaceOfLivingWithoutParametersShowTitle() {
        assertEquals("Нью-Йоркский зоопарк", alex.getPlaceOfLiving(), "Место проживание Алекса указано неверно");
    }

    @Test
    public void getKittensWithoutParametersShowZeroKittens() {
        assertEquals(0, alex.getKittens(), "У Алекса нет львят");
    }

}
