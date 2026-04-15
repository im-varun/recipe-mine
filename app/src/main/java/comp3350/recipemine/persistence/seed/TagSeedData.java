package comp3350.recipemine.persistence.seed;

import comp3350.recipemine.objects.Tag;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A utility class that provides a list of seed tags to be used in the stub and real tag repositories.
 */
public class TagSeedData {
    private TagSeedData() {}

    /**
     * Generates a list of nine sample seed tags
     * @return An unmodifiable list of seed tags to be used in the stub and real tag repositories.
     */
    public static List<Tag> getSeedTags() {
        List<Tag> seedTags = new ArrayList<>();

        seedTags.add(createVegetarianTag());
        seedTags.add(createVeganTag());
        seedTags.add(createGlutenFreeTag());
        seedTags.add(createItalianTag());
        seedTags.add(createMexicanTag());
        seedTags.add(createAsianTag());
        seedTags.add(createChristmasTag());
        seedTags.add(createBBQTag());
        seedTags.add(createQuickMealTag());

        return Collections.unmodifiableList(seedTags);
    }

    private static Tag createVegetarianTag() {
        return new Tag("Vegetarian");
    }

    private static Tag createVeganTag() {
        return new Tag("Vegan");
    }

    private static Tag createGlutenFreeTag() {
        return new Tag("Gluten Free");
    }

    private static Tag createItalianTag() {
        return new Tag("Italian");
    }

    private static Tag createMexicanTag() {
        return new Tag("Mexican");
    }

    private static Tag createAsianTag() {
        return new Tag("Asian");
    }

    private static Tag createChristmasTag() {
        return new Tag("Christmas");
    }

    private static Tag createBBQTag() {
        return new Tag("BBQ");
    }

    private static Tag createQuickMealTag() {
        return new Tag("Quick Meal");
    }
}