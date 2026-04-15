package comp3350.recipemine.exceptions;

/**
 * Exception thrown when an invalid ID is encountered.
 */
public class InvalidIdException extends IllegalArgumentException {
    public InvalidIdException(String message) {
        super(message);
    }
}
