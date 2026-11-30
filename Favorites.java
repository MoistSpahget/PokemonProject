import java.util.ArrayList;

public class Favorites {

    private ArrayList<Pokemon> favoriteList;

    public Favorites() {
        favoriteList = new ArrayList<Pokemon>();
    }

    public boolean addFavorite(Pokemon p) {
        if (favoriteList.contains(p)) {
            return false;
        }
        favoriteList.add(p);
        p.setFavorite(true);
        return true;
    }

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
