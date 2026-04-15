package comp3350.recipemine.business.validators;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import comp3350.recipemine.exceptions.InvalidSearchException;

public class RecipeSearchValidatorTest {
    @Test
    public void validateSearch_nullQuery_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                RecipeSearchValidator.validateSearch(null)
        );
    }

    @Test
    public void validateSearch_emptyQuery_shouldThrowInvalidSearchException() {
        assertThrows(InvalidSearchException.class, () ->
                RecipeSearchValidator.validateSearch("")
        );
    }

    @Test
    public void validateSearch_whitespaceQuery_shouldThrowInvalidSearchException() {
        assertThrows(InvalidSearchException.class, () ->
                RecipeSearchValidator.validateSearch("   ")
        );
    }

    @Test
    public void validateSearch_queryTooShort_shouldThrowInvalidSearchException() {
        String query = "a";

        assertThrows(InvalidSearchException.class, () ->
                RecipeSearchValidator.validateSearch(query)
        );
    }

    @Test
    public void validateSearch_queryTooLong_shouldThrowInvalidSearchException() {
        String longQuery = "a".repeat(1000);

        assertThrows(InvalidSearchException.class, () ->
                RecipeSearchValidator.validateSearch(longQuery)
        );
    }

    @Test
    public void validateSearch_invalidCharacters_shouldThrowInvalidSearchException() {
        String query = "pasta@recipe";

        assertThrows(InvalidSearchException.class, () ->
                RecipeSearchValidator.validateSearch(query)
        );
    }

    @Test
    public void validateSearch_validQuery_shouldNotThrowException() {
        String query = "pasta recipe";

        assertDoesNotThrow(() ->
                RecipeSearchValidator.validateSearch(query)
        );
    }

    @Test
    public void validateSearch_validQueryWithSpaces_shouldPass() {
        String query = "   chicken soup   ";

        assertDoesNotThrow(() ->
                RecipeSearchValidator.validateSearch(query)
        );
    }
}
