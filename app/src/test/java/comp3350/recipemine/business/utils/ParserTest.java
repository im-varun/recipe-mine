package comp3350.recipemine.business.utils;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ParserTest {
    @Test
    public void parseStringToInt_validNumber_shouldReturnInt() {
        int result = Parser.parseStringToInt("42");

        assertEquals(42, result);
    }

    @Test
    public void parseStringToInt_negativeNumber_shouldReturnInt() {
        int result = Parser.parseStringToInt("-10");

        assertEquals(-10, result);
    }

    @Test
    public void parseStringToInt_invalidString_shouldReturnZero() {
        int result = Parser.parseStringToInt("abc");

        assertEquals(0, result);
    }

    @Test
    public void parseStringToInt_emptyString_shouldReturnZero() {
        int result = Parser.parseStringToInt("");

        assertEquals(0, result);
    }

    @Test
    public void parseStringToInt_nullString_shouldReturnZero() {
        int result = Parser.parseStringToInt(null);

        assertEquals(0, result);
    }

    @Test
    public void parseStringToDouble_validDouble_shouldReturnDouble() {
        double result = Parser.parseStringToDouble("3.14");

        assertEquals(3.14, result);
    }

    @Test
    public void parseStringToDouble_integerString_shouldReturnDouble() {
        double result = Parser.parseStringToDouble("10");

        assertEquals(10.0, result);
    }

    @Test
    public void parseStringToDouble_negativeDouble_shouldReturnDouble() {
        double result = Parser.parseStringToDouble("-2.5");

        assertEquals(-2.5, result);
    }

    @Test
    public void parseStringToDouble_invalidString_shouldReturnZero() {
        double result = Parser.parseStringToDouble("abc");

        assertEquals(0.0, result);
    }

    @Test
    public void parseStringToDouble_emptyString_shouldReturnZero() {
        double result = Parser.parseStringToDouble("");

        assertEquals(0.0, result);
    }

    @Test
    public void parseStringToDouble_nullString_shouldReturnZero() {
        double result = Parser.parseStringToDouble(null);

        assertEquals(0.0, result);
    }
}
