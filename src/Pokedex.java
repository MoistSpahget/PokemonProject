import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

/**
 * Pokedex manages the whole collection of entries.
 * It uses TWO data structures:
 *   - an ArrayList (keeps entries in order, easy to loop through)
 *   - a HashMap   (finds a Pokemon by its number very quickly)
 * Both always hold the same Pokemon.
 */
public class Pokedex {

    private ArrayList<DexEntry> pokemonList;
    private HashMap<Integer, Pokemon> pokemonMap;

    public Pokedex() {
        pokemonList = new ArrayList<DexEntry>();
        pokemonMap = new HashMap<Integer, Pokemon>();
    }

    /** Adds a Pokemon. Returns false if that Pokedex number is already used. */
    public boolean addPokemon(Pokemon p) {
        if (pokemonMap.containsKey(p.getPokedexNum())) {
            return false;
        }
        pokemonList.add(p);
        pokemonMap.put(p.getPokedexNum(), p);
        return true;
    }

    /** Removes the Pokemon with this number. Returns the removed Pokemon, or null. */
    public Pokemon removePokemon(int number) {
        Pokemon p = pokemonMap.get(number);
        if (p == null) {
            return null;
        }
        pokemonList.remove(p);
        pokemonMap.remove(number);
        return p;
    }

    /** Finds a Pokemon by exact name (ignores upper/lower case). Returns null if not found. */
    public Pokemon findPokemon(String name) {
        for (int i = 0; i < pokemonList.size(); i++) {
            Pokemon p = (Pokemon) pokemonList.get(i);
            if (p.getName().equalsIgnoreCase(name.trim())) {
                return p;
            }
        }
        return null;
    }

    /** Finds a Pokemon by its number using the HashMap. Returns null if not found. */
    public Pokemon findByNumber(int number) {
        return pokemonMap.get(number);
    }

    /** Shows every entry. Uses the DexEntry interface (polymorphism). */
    public void displayAll() {
        if (pokemonList.isEmpty()) {
            System.out.println("The Pokedex is empty.");
            return;
        }
        for (int i = 0; i < pokemonList.size(); i++) {
            DexEntry entry = pokemonList.get(i);
            entry.displayInfo();
        }
        System.out.println(pokemonList.size() + " Pokemon in the Pokedex.");
    }

    /** Gives the Search and Favorites classes access to the entries. */
    public ArrayList<DexEntry> getAllEntries() {
        return pokemonList;
    }

    public int size() {
        return pokemonList.size();
    }

    /** Writes every Pokemon to a text file, one per line. Returns true if it worked. */
    public boolean save(String filename) {
        try {
            PrintWriter out = new PrintWriter(new FileWriter(filename));
            for (int i = 0; i < pokemonList.size(); i++) {
                Pokemon p = (Pokemon) pokemonList.get(i);
                out.println(p.toFileString());
            }
            out.close();
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /**
     * Reads Pokemon from a text file. The old contents are cleared only
     * if the file can be opened. Returns the number loaded, or -1 if the
     * file was not found.
     */
    public int load(String filename) {
        Scanner fileInput;
        try {
            fileInput = new Scanner(new File(filename));
        } catch (FileNotFoundException e) {
            return -1;
        }
        pokemonList.clear();
        pokemonMap.clear();
        int count = 0;
        while (fileInput.hasNextLine()) {
            String line = fileInput.nextLine();
            Pokemon p = Pokemon.fromFileString(line);
            if (p != null && addPokemon(p)) {
                count++;
            }
        }
        fileInput.close();
        return count;
    }
}
