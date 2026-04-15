package comp3350.recipemine.exceptions;

/**
 * Exception thrown when an invalid scaling operation is attempted on a recipe's ingredients.
 */
public class InvalidScalingException extends IllegalArgumentException {
    public InvalidScalingException(String message) {
        super(message);
    }
}
