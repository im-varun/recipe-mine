package comp3350.recipemine.objects;

/**
 * Represents a tag that can be associated with a recipe.
 */
public class Tag {
    private final int id;
    private final String name;

    public Tag(String name) {
        this(-1, name);
    }

    public Tag(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public Tag(Tag other) {
        this(other.id, other.name);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
