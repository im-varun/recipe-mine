package comp3350.recipemine.exceptions;

/**
 * Exception thrown when an invalid search is performed.
 */
public class InvalidSearchException extends IllegalArgumentException {
    public InvalidSearchException(String message) {
        super(message);
    }
}
