import org.example.Address;
import org.example.Main;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {
    @Test
    void isPostalCodeValid_withTheStandardFormat() {
        String str = "G9J2H7";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isPostalCodeValid_withALongerLength() {
        String str = "G9J2H7M#U4";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isPostalCodeValid_withANUll() {
        String str = null;
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isPostalCodeValid_withReverse() {
        String str = "9G2J7H";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isPostalCodeValid_withSpecialCharacters() {
        String str = "G&K*P@";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(str);

        Assertions.assertEquals(expected, result);
    }
}
