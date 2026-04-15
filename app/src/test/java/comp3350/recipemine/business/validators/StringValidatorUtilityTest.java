package comp3350.recipemine.business.validators;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class StringValidatorUtilityTest {
    @Test
    public void isTooShort_stringLengthOne_shouldReturnTrue() {
        boolean result = StringValidatorUtility.isTooShort("a");

        assertTrue(result);
    }

    @Test
    public void isTooShort_stringLengthTwo_shouldReturnFalse() {
        boolean result = StringValidatorUtility.isTooShort("ab");

        assertFalse(result);
    }

    @Test
    public void isTooLong_stringLength255_shouldReturnFalse() {
        String exactLimitString = "a".repeat(255);
        boolean result = StringValidatorUtility.isTooLong(exactLimitString);

        assertFalse(result);
    }

    @Test
    public void isTooLong_stringLength256_shouldReturnTrue() {
        String overLimitString = "a".repeat(256);
        boolean result = StringValidatorUtility.isTooLong(overLimitString);

        assertTrue(result);
    }

    @Test
    public void containsNonAlphanumeric_onlyLetters_shouldReturnFalse() {
        boolean result = StringValidatorUtility.containsNonAlphanumeric("Chicken");

        assertFalse(result);
    }

    @Test
    public void containsNonAlphanumeric_lettersNumbersAndSpaces_shouldReturnFalse() {
        boolean result = StringValidatorUtility.containsNonAlphanumeric("Chicken Soup 123");

        assertFalse(result);
    }

    @Test
    public void containsNonAlphanumeric_specialCharacters_shouldReturnTrue() {
        boolean result = StringValidatorUtility.containsNonAlphanumeric("Chicken@Soup!");

        assertTrue(result);
    }

    @Test
    public void containsNonAlphanumeric_emptyString_shouldReturnTrue() {
        boolean result = StringValidatorUtility.containsNonAlphanumeric("");

        assertTrue(result);
    }
}
