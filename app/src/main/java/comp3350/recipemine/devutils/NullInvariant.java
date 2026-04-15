package comp3350.recipemine.devutils;

/**
 * A utility class that provides a method to check for null invariants.
 */
public class NullInvariant {
    private NullInvariant() {}

    /**
     * Checks if the provided object is null and throws an IllegalArgumentException with the specified
     * error message if it is.
     * @param obj The object to check for nullity.
     * @param errorMessage The error message to include in the exception if the object is null.
     * @throws IllegalArgumentException If the provided object is null.
     */
    public static void checkNullInvariant(Object obj, String errorMessage) {
        if (obj == null) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
