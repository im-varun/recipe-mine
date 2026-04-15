package comp3350.recipemine.exceptions;

/**
 * Exception thrown when an error occurs during tag storage operations.
 */
public class TagStorageException extends RuntimeException {
    public TagStorageException(String message) {
        super(message);
    }
}
