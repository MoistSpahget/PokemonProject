import java.util.ArrayList;

/**
 * Favorites keeps the Pokemon the user has marked as favorites.
 * It does not copy Pokemon; it holds references to the same objects
 * that are stored in the Pokedex.
 */
public class Favorites {

    private ArrayList<Pokemon> favoriteList;

    public Favorites() {
        favoriteList = new ArrayList<Pokemon>();
    }

    /** Adds a favorite. Returns false if it was already a favorite. */
    public boolean addFavorite(Pokemon p) {
        if (favoriteList.contains(p)) {
            return false;
        }
        favoriteList.add(p);
        p.setFavorite(true);
        return true;
    }

    /** Removes a favorite. Returns false if it was not a favorite. */
    public boolean removeFavorite(Pokemon p) {
        if (!favoriteList.contains(p)) {
            return false;
        }
        favoriteList.remove(p);
        p.setFavorite(false);
        return true;
    }

    public void displayFavorites() {
        if (favoriteList.isEmpty()) {
            System.out.println("You have no favorites yet.");
            return;
        }
        for (int i = 0; i < favoriteList.size(); i++) {
            favoriteList.get(i).displayInfo();
        }
    }

    /** Rebuilds the list from a Pokedex (used after loading a file). */
    public void rebuild(Pokedex pokedex) {
        favoriteList.clear();
        ArrayList<DexEntry> entries = pokedex.getAllEntries();
        for (int i = 0; i < entries.size(); i++) {
            Pokemon p = (Pokemon) entries.get(i);
            if (p.isFavorite()) {
                favoriteList.add(p);
            }
        }
    }
}
