package comp3350.recipemine.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import comp3350.recipemine.R;
import comp3350.recipemine.objects.Recipe;
import java.util.List;
import java.util.ArrayList;

/**
 * Adapter for displaying a list of recipes in a RecyclerView.
 * Handles recipe item clicks and favorite button clicks.
 */
public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder> {
    private List<Recipe> recipes = new ArrayList<>();
    private final OnRecipeClickListener recipeClickListener;
    private final OnFavoriteClickListener favoriteClickListener;

    public interface OnRecipeClickListener {
        void onRecipeClick(int recipeId);
    }

    public interface OnFavoriteClickListener {
        void onFavoriteClick(int recipeId);
    }

    public RecipeAdapter(List<Recipe> recipes, OnRecipeClickListener recipeClickListener, OnFavoriteClickListener favoriteClickListener) {
        this.recipeClickListener = recipeClickListener;
        this.favoriteClickListener = favoriteClickListener;
        setRecipes(recipes);
    }

    /**
     * Updates the list of recipes and notifies the adapter to refresh the RecyclerView.
     * @param recipes The new list of recipes to display; if null, an empty list will be set.
     */
    public void setRecipes(List<Recipe> recipes) {
        if (recipes != null) {
            this.recipes = new ArrayList<>(recipes);
        } else {
            this.recipes = new ArrayList<>();
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recipe, parent, false);
        return new RecipeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecipeViewHolder holder, int position) {
        Recipe recipe = recipes.get(position);
        holder.bind(recipe, recipeClickListener, favoriteClickListener);
    }

    @Override
    public int getItemCount() {
        return recipes.size();
    }

    /**
     * ViewHolder class for recipe items in the RecyclerView. Binds recipe data to the item view and
     * handles click events.
     */
    public static class RecipeViewHolder extends RecyclerView.ViewHolder {
        private final TextView textRecipeTitle;
        private final ImageButton buttonRecipeFavorite;

        public RecipeViewHolder(@NonNull View itemView) {
            super(itemView);
            this.textRecipeTitle = itemView.findViewById(R.id.tvRecipeTitle);
            this.buttonRecipeFavorite = itemView.findViewById(R.id.btnRecipeFavorite);
        }

        /**
         * Binds the recipe data to the item view and sets up click listeners for the recipe item and
         * favorite button.
         * @param recipe The recipe data to bind to the item view.
         * @param recipeClickListener Listener for handling clicks on the recipe item; can be null.
         * @param favoriteClickListener Listener for handling clicks on the favorite button; can be null.
         */
        public void bind(final Recipe recipe, final OnRecipeClickListener recipeClickListener, final OnFavoriteClickListener favoriteClickListener) {
            textRecipeTitle.setText(recipe.getTitle());

            int starDrawable = recipe.isFavorite() ? android.R.drawable.btn_star_big_on : android.R.drawable.btn_star_big_off;
            buttonRecipeFavorite.setImageResource(starDrawable);

            itemView.setOnClickListener(v -> {
                if (recipeClickListener != null) {
                    recipeClickListener.onRecipeClick(recipe.getId());
                }
            });

            buttonRecipeFavorite.setOnClickListener(v -> {
                if (favoriteClickListener != null) {
                    favoriteClickListener.onFavoriteClick(recipe.getId());
                }
            });
        }
    }
}
