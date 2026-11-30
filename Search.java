import java.util.ArrayList;

public class Search {

    private Pokedex pokedex;

    public Search(Pokedex pokedex) {
        this.pokedex = pokedex;
    }

    public Pokemon byName(String name) {
        return pokedex.findPokemon(name);
    }

    public Pokemon byNumber(int number) {
        return pokedex.findByNumber(number);
    }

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
