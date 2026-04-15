package comp3350.recipemine.exceptions;

/**
 * Exception thrown when an error occurs during recipe-tag storage operations.
 */
public class RecipeTagStorageException extends RuntimeException {
    public RecipeTagStorageException(String message) {
        super(message);
    }
}
