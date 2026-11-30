import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;


public class Pokedex {

    private ArrayList<DexEntry> pokemonList;
    private HashMap<Integer, Pokemon> pokemonMap;

    public Pokedex() {
        pokemonList = new ArrayList<DexEntry>();
        pokemonMap = new HashMap<Integer, Pokemon>();
    }

    public boolean addPokemon(Pokemon p) {
        if (pokemonMap.containsKey(p.getPokedexNum())) {
            return false;
        }
        pokemonList.add(p);
        pokemonMap.put(p.getPokedexNum(), p);
        return true;
    }

    public Pokemon removePokemon(int number) {
        Pokemon p = pokemonMap.get(number);
        if (p == null) {
            return null;
        }
        pokemonList.remove(p);
        pokemonMap.remove(number);
        return p;
    }

    public Pokemon findPokemon(String name) {
        for (int i = 0; i < pokemonList.size(); i++) {
            Pokemon p = (Pokemon) pokemonList.get(i);
            if (p.getName().equalsIgnoreCase(name.trim())) {
                return p;
            }
        }
        return null;
    }

    public Pokemon findByNumber(int number) {
        return pokemonMap.get(number);
    }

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

    public ArrayList<DexEntry> getAllEntries() {
        return pokemonList;
    }

    public int size() {
        return pokemonList.size();
    }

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
