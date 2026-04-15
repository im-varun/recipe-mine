package comp3350.recipemine.objects;

/**
 * Represents a recipe's ingredient, consisting of a name, unit of measurement, and quantity.
 */
public class Ingredient {
    private final String name;
    private final String unit;
    private final double quantity;

    public Ingredient(String name, String unit, double quantity) {
        this.name = name;
        this.unit = unit;
        this.quantity = quantity;
    }

    public Ingredient(Ingredient other) {
        this(other.name, other.unit, other.quantity);
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public double getQuantity() {
        return quantity;
    }
}
