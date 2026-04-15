package comp3350.recipemine.business.managers;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import comp3350.recipemine.objects.Tag;
import comp3350.recipemine.exceptions.InvalidTagException;
import comp3350.recipemine.exceptions.TagStorageException;
import comp3350.recipemine.persistence.interfaces.ITagRepository;

@ExtendWith(MockitoExtension.class)
public class GlobalTagManagerTest {
    private ITagRepository tagRepositoryMock;
    private GlobalTagManager globalTagManager;

    @BeforeEach
    public void setUp() {
        tagRepositoryMock = mock(ITagRepository.class);
        globalTagManager = new GlobalTagManager(tagRepositoryMock);
    }

    @Test
    public void getAllTags_defaultState_shouldReturnList() {
        when(tagRepositoryMock.getAllTags()).thenReturn(new ArrayList<>());

        List<Tag> result = globalTagManager.getAllTags();

        assertNotNull(result);
    }

    @Test
    public void addTag_nullTag_shouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () ->
                globalTagManager.addTag(null)
        );
    }

    @Test
    public void addTag_invalidTag_shouldThrowInvalidTagException() {
        Tag invalidTag = new Tag("");

        assertThrows(InvalidTagException.class, () ->
                globalTagManager.addTag(invalidTag)
        );
    }

    @Test
    public void addTag_repositoryFails_shouldThrowTagStorageException() {
        when(tagRepositoryMock.addTag(any(Tag.class))).thenReturn(false);

        Tag validTag = new Tag("Healthy");

        assertThrows(TagStorageException.class, () ->
                globalTagManager.addTag(validTag)
        );
    }

    @Test
    public void addTag_validTag_shouldAddSuccessfully() {
        when(tagRepositoryMock.addTag(any(Tag.class))).thenReturn(true);

        List<Tag> fakeList = new ArrayList<>();
        fakeList.add(new Tag("Gluten Free"));

        when(tagRepositoryMock.getAllTags()).thenReturn(fakeList);

        Tag validTag = new Tag("Gluten Free");

        assertDoesNotThrow(() ->
                globalTagManager.addTag(validTag)
        );

        List<Tag> allTags = globalTagManager.getAllTags();

        assertTrue(allTags.stream()
                .anyMatch(tag -> tag.getName().equals("Gluten Free")));
    }
}
