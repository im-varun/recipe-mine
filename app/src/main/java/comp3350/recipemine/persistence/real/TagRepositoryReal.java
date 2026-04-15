package comp3350.recipemine.persistence.real;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import comp3350.recipemine.objects.Tag;
import comp3350.recipemine.devutils.DeveloperExceptionStrings;
import comp3350.recipemine.devutils.NullInvariant;
import comp3350.recipemine.persistence.interfaces.ITagRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

/**
 * A real implementation of the ITagRepository interface that interacts with a SQLite database to
 * manage Tag objects.
 */
public class TagRepositoryReal implements ITagRepository {
    private final RealDatabaseHelper realDatabaseHelper;

    public TagRepositoryReal(RealDatabaseHelper realDatabaseHelper) {
        this.realDatabaseHelper = realDatabaseHelper;
    }

    @Override
    public List<Tag> getAllTags() {
        SQLiteDatabase db = realDatabaseHelper.getReadableDatabase();
        Cursor cursor = db.query(
                RealDatabaseHelper.TABLE_TAGS,
                null,
                null,
                null,
                null,
                null,
                null
        );

        List<Tag> allTags = new ArrayList<>();
        try {
            while (cursor.moveToNext()) {
                Tag tag = RealDataMapper.cursorToTag(cursor);
                allTags.add(tag);
            }
        } finally {
            cursor.close();
        }

        return Collections.unmodifiableList(allTags);
    }

    @Override
    public boolean addTag(Tag newTag) {
        NullInvariant.checkNullInvariant(newTag, DeveloperExceptionStrings.TAG_NULL);

        SQLiteDatabase db = realDatabaseHelper.getWritableDatabase();

        ContentValues values = RealDataMapper.tagToContentValues(newTag);

        long result = db.insert(RealDatabaseHelper.TABLE_TAGS, null, values);

        return result != -1;
    }
}
