package comp3350.recipemine.business.validators;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import comp3350.recipemine.exceptions.InvalidIdException;

public class IdValidatorTest {
    @Test
    public void validateId_zeroId_shouldThrowInvalidIdException() {
        assertThrows(InvalidIdException.class, () ->
                IdValidator.validateId(0)
        );
    }

    @Test
    public void validateId_negativeId_shouldThrowInvalidIdException() {
        assertThrows(InvalidIdException.class, () ->
                IdValidator.validateId(-1)
        );
    }

    @Test
    public void validateId_positiveId_shouldNotThrowException() {
        assertDoesNotThrow(() ->
                IdValidator.validateId(1)
        );
    }

    @Test
    public void validateId_largePositiveId_shouldNotThrowException() {
        assertDoesNotThrow(() ->
                IdValidator.validateId(Integer.MAX_VALUE)
        );
    }
}
