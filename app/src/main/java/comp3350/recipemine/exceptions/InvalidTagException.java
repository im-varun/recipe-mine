package comp3350.recipemine.exceptions;

/**
 * Exception thrown when an invalid tag is encountered.
 */
public class InvalidTagException extends IllegalArgumentException {
    public InvalidTagException(String message) {
        super(message);
    }
}
