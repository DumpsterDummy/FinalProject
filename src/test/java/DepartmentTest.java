import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    @Test
    void isDepartmentNameValid_LettersAndSpaces() {
        String str = "computer science";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isDepartmentNameValid_Null() {
        String str = null;
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isDepartmentNameValid_LettersAndSpacesWithDigits() {
        String str = "calculus 1";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isDepartmentNameValid_LCapitalAndMiniscule() {
        String str = "ALgebrA";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(str);

        Assertions.assertEquals(expected, result);
    }

}