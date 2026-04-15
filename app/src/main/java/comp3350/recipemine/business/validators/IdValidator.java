package comp3350.recipemine.business.validators;

import comp3350.recipemine.exceptions.InvalidIdException;
import comp3350.recipemine.business.constants.BusinessExceptionStrings;

/**
 * A validator class for validating IDs in the application.
 */
public class IdValidator {
    private IdValidator() {}

    /**
     * Validates the given ID.
     * @param id The ID to be validated.
     * @throws InvalidIdException If the ID is not a positive integer.
     */
    public static void validateId(int id) throws InvalidIdException {
        if (id <= 0) {
            throw new InvalidIdException(BusinessExceptionStrings.ID_INVALID);
        }
    }
}
