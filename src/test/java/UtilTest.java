import org.example.Util;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UtilTest {
    @Test
    void toTitleCase_SingularWord() {
        String str = "maven";
        String expected = "Maven";
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void toTitleCase_WithNull() {
        String str = null;
        String expected = null;
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void toTitleCase_TwoWords() {
        String str = "computer science";
        String expected = "Computer Science";
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void toTitleCase_IsEmpty() {
        String str = "";
        String expected = "";
        String result = Util.toTitleCase(str);

        Assertions.assertEquals(expected, result);
    }
}