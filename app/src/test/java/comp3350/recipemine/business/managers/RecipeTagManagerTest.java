package comp3350.recipemine.business.managers;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import comp3350.recipemine.business.constants.BusinessExceptionStrings;
import comp3350.recipemine.exceptions.RecipeTagStorageException;
import comp3350.recipemine.objects.SelectableTag;
import comp3350.recipemine.objects.Tag;
import comp3350.recipemine.persistence.interfaces.IRecipeTagRepository;
import comp3350.recipemine.persistence.interfaces.ITagRepository;

@ExtendWith(MockitoExtension.class)
public class RecipeTagManagerTest {
    @Mock private ITagRepository tagRepo;
    @Mock private IRecipeTagRepository recipeTagRepo;

    private Tag tag1;
    private Tag tag2;
    private RecipeTagManager recipeTagManager;

    @BeforeEach
    public void setUp() {
        tag1 = new Tag("Vegan") {
            @Override public int getId() { return 1; }
        };
        tag2 = new Tag("Spicy") {
            @Override public int getId() { return 2; }
        };

        recipeTagManager = new RecipeTagManager(tagRepo, recipeTagRepo);
    }

    @Test
    public void getSelectableTagsByRecipeId_shouldMapAssignedStatusCorrectly() {
        when(tagRepo.getAllTags()).thenReturn(List.of(tag1, tag2));
        when(recipeTagRepo.getTagIdsByRecipeId(1)).thenReturn(List.of(1));

        List<SelectableTag> result = recipeTagManager.getSelectableTagsByRecipeId(1);

        assertEquals(2, result.size());
        assertEquals(tag1.getName(), result.get(0).getTag().getName());
        assertTrue(result.get(0).isSelected());
        assertEquals(tag2.getName(), result.get(1).getTag().getName());
        assertFalse(result.get(1).isSelected());
    }

    @Test
    public void toggleTagForRecipe_shouldAssignNewTag_whenNotCurrentlyAssigned() {
        when(recipeTagRepo.getTagIdsByRecipeId(1)).thenReturn(List.of(1));
        when(recipeTagRepo.linkTagToRecipe(1, 2)).thenReturn(true);

        assertDoesNotThrow(() -> recipeTagManager.toggleTagForRecipe(1, tag2.getId(), true));
    }

    @Test
    public void toggleTagForRecipe_shouldUnassignExistingTag_whenCurrentlyAssigned() {
        when(recipeTagRepo.getTagIdsByRecipeId(1)).thenReturn(List.of(1));
        when(recipeTagRepo.unlinkTagFromRecipe(1, 1)).thenReturn(true);

        assertDoesNotThrow(() -> recipeTagManager.toggleTagForRecipe(1, tag1.getId(), false));
    }

    @Test
    public void toggleTagForRecipe_shouldDoNothing_whenAlreadyAssignedAndShouldBeAssigned() {
        when(recipeTagRepo.getTagIdsByRecipeId(1)).thenReturn(List.of(1));

        assertDoesNotThrow(() -> recipeTagManager.toggleTagForRecipe(1, tag1.getId(), true));
        verify(recipeTagRepo, never()).linkTagToRecipe(anyInt(), anyInt());
    }

    @Test
    public void toggleTagForRecipe_shouldDoNothing_whenNotAssignedAndShouldNotBeAssigned() {
        when(recipeTagRepo.getTagIdsByRecipeId(1)).thenReturn(List.of(1));

        assertDoesNotThrow(() -> recipeTagManager.toggleTagForRecipe(1, tag2.getId(), false));
        verify(recipeTagRepo, never()).unlinkTagFromRecipe(anyInt(), anyInt());
    }

    @Test
    public void toggleTagForRecipe_linkFails_shouldThrowRecipeTagStorageException() {
        when(recipeTagRepo.getTagIdsByRecipeId(1)).thenReturn(List.of(1));
        when(recipeTagRepo.linkTagToRecipe(1, 2)).thenReturn(false);

        RecipeTagStorageException e = assertThrows(RecipeTagStorageException.class, () ->
                recipeTagManager.toggleTagForRecipe(1, tag2.getId(), true)
        );
        assertEquals(BusinessExceptionStrings.RECIPE_TAG_TOGGLE_FAILED, e.getMessage());
    }

    @Test
    public void toggleTagForRecipe_unlinkFails_shouldThrowRecipeTagStorageException() {
        when(recipeTagRepo.getTagIdsByRecipeId(1)).thenReturn(List.of(1));
        when(recipeTagRepo.unlinkTagFromRecipe(1, 1)).thenReturn(false);

        RecipeTagStorageException e = assertThrows(RecipeTagStorageException.class, () ->
                recipeTagManager.toggleTagForRecipe(1, tag1.getId(), false)
        );
        assertEquals(BusinessExceptionStrings.RECIPE_TAG_TOGGLE_FAILED, e.getMessage());
    }
}