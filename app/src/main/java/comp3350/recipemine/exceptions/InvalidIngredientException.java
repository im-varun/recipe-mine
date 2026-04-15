package comp3350.recipemine.exceptions;

/**
 * Exception thrown when an invalid ingredient is encountered.
 */
public class InvalidIngredientException extends IllegalArgumentException {
    public InvalidIngredientException(String message) {
        super(message);
    }
}
