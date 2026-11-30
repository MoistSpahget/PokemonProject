import java.util.ArrayList;

/**
 * Search looks through a Pokedex using different criteria:
 * name, number, or type.
 */
public class Search {

    private Pokedex pokedex;

    public Search(Pokedex pokedex) {
        this.pokedex = pokedex;
    }

    /** Exact name match. Returns null if not found. */
    public Pokemon byName(String name) {
        return pokedex.findPokemon(name);
    }

    /** Number match. Returns null if not found. */
    public Pokemon byNumber(int number) {
        return pokedex.findByNumber(number);
    }

    /** Returns every Pokemon whose type contains the text (for example "fire"). */
    public ArrayList<Pokemon> byType(String type) {
        ArrayList<Pokemon> results = new ArrayList<Pokemon>();
        ArrayList<DexEntry> entries = pokedex.getAllEntries();
        String wanted = type.trim().toLowerCase();
        for (int i = 0; i < entries.size(); i++) {
            Pokemon p = (Pokemon) entries.get(i);
            if (p.getType().toLowerCase().contains(wanted)) {
                results.add(p);
            }
        }
        return results;
    }
}
