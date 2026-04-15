package comp3350.recipemine.objects;

import java.util.List;
import java.util.Collections;

/**
 * Represents a set of predefined standard units of measurement for recipe ingredients. The application
 * will always use these units when displaying ingredient quantities, or taking it as user input,
 * ensuring consistency across the application.
 */
public class IngredientUnitType {
    public static final String CUPS = "cups";
    public static final String TBSP = "tbsp";
    public static final String TSP = "tsp";
    public static final String SLICES = "slices";
    public static final String WHOLE = "whole";
    public static final String GRAMS = "grams";
    public static final String CLOVES = "cloves";
    public static final String LEAVES = "leaves";
    public static final String HEADS = "heads";
    public static final String CANS = "cans";
    public static final String PINCH = "pinch";
    public static final String BUNCH = "bunch";
    public static final String ML = "ml";

    private static final List<String> ALL_UNITS = Collections.unmodifiableList(List.of(
            CUPS, TBSP, TSP, SLICES, WHOLE, GRAMS, CLOVES, LEAVES, HEADS, CANS, PINCH, BUNCH, ML
    ));

    private IngredientUnitType() {}

    public static List<String> getAllUnits() {
        return ALL_UNITS;
    }
}
