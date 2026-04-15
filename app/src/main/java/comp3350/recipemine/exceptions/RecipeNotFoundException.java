package comp3350.recipemine.exceptions;

/**
 * Exception thrown when an operation attempts to access a recipe that does not exist.
 */
public class RecipeNotFoundException extends RuntimeException {
    public RecipeNotFoundException(String message) {
        super(message);
    }
}
