package comp3350.recipemine.exceptions;

/**
 * Exception thrown when an invalid recipe is encountered.
 */
public class InvalidRecipeException extends IllegalArgumentException {
    public InvalidRecipeException(String message) {
        super(message);
    }
}
