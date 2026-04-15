package comp3350.recipemine.exceptions;

/**
 * Exception thrown when an error occurs during recipe storage operations.
 */
public class RecipeStorageException extends RuntimeException {
    public RecipeStorageException(String message) {
        super(message);
    }
}
