package comp3350.recipemine.objects;

import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a recipe, consisting of a title, number of servings, a list of ingredients, a description,
 * and a favorite status.
 */
public class Recipe {
    private final int id;
    private final String title;
    private final int servings;
    private List<Ingredient> ingredients;
    private final String description;
    private boolean isFavorite;

    public Recipe(String title, int servings, List<Ingredient> ingredients, String description) {
        this(-1, title, servings, ingredients, description, false);
    }

    public Recipe(int id, String title, int servings, List<Ingredient> ingredients, String description, boolean isFavorite) {
        this.id = id;
        this.title = title;
        this.servings = servings;
        this.description = description;
        this.isFavorite = isFavorite;

        setIngredients(ingredients);
    }

    public Recipe(int id, String title, int servings, String description, boolean isFavorite) {
        this(id, title, servings, new ArrayList<>(), description, isFavorite);
    }

    public Recipe(Recipe other) {
        this(other.id, other.title, other.servings, other.getIngredients(), other.description, other.isFavorite);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getServings() {
        return servings;
    }

    public List<Ingredient> getIngredients() {
        return Collections.unmodifiableList(ingredients);
    }

    public void setIngredients(List<Ingredient> ingredients) {
        this.ingredients = new ArrayList<>();
        if (ingredients != null) {
            for (Ingredient ingredient : ingredients) {
                this.ingredients.add(new Ingredient(ingredient));
            }
        }
    }

    public String getDescription() {
        return description;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }

    @Override
    public String toString() {
        return title;
    }
}
