package comp3350.recipemine.business.validators;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import comp3350.recipemine.exceptions.InvalidTagException;
import comp3350.recipemine.objects.Tag;

public class TagValidatorTest {
    @Test
    public void validateTag_nullTag_shouldThrowDeveloperException() {
        assertThrows(IllegalArgumentException.class, () -> {
            TagValidator.validateTag(null);
        });
    }

    @Test
    public void validateTag_nullName_shouldThrowDeveloperException() {
        Tag tag = new Tag(1, null);

        assertThrows(IllegalArgumentException.class, () -> {
            TagValidator.validateTag(tag);
        });
    }

    @Test
    public void validateTag_emptyName_shouldThrowInvalidTagException() {
        Tag tag = new Tag("");

        assertThrows(InvalidTagException.class, () -> {
            TagValidator.validateTag(tag);
        });
    }

    @Test
    public void validateTag_whitespaceName_shouldThrowInvalidTagException() {
        Tag tag = new Tag("   ");

        assertThrows(InvalidTagException.class, () -> {
            TagValidator.validateTag(tag);
        });
    }

    @Test
    public void validateTag_nameTooShort_shouldThrowInvalidTagException() {
        Tag tag = new Tag("a");   // assuming minimum length > 1

        assertThrows(InvalidTagException.class, () -> {
            TagValidator.validateTag(tag);
        });
    }

    @Test
    public void validateTag_nameTooLong_shouldThrowInvalidTagException() {
        String longName = "a".repeat(1000);
        Tag tag = new Tag(longName);

        assertThrows(InvalidTagException.class, () -> {
            TagValidator.validateTag(tag);
        });
    }

    @Test
    public void validateTag_invalidCharacters_shouldThrowInvalidTagException() {
        Tag tag = new Tag("tag@123");

        assertThrows(InvalidTagException.class, () -> {
            TagValidator.validateTag(tag);
        });
    }

    @Test
    public void validateTag_validName_shouldNotThrowException() {
        Tag tag = new Tag("Tag123");

        assertDoesNotThrow(() -> {
            TagValidator.validateTag(tag);
        });
    }

    @Test
    public void validateTag_validNameWithSpaces_shouldTrimAndPass() {
        Tag tag = new Tag("  ValidTag  ");

        assertDoesNotThrow(() -> {
            TagValidator.validateTag(tag);
        });
    }
}
