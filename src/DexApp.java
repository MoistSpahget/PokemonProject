import java.util.ArrayList;
import java.util.Scanner;

/**
 * DexApp is the main program. It shows the menu, reads the user's
 * choices, and connects the other classes together.
 */
public class DexApp {

    private static final String SAVE_FILE = "pokedex.txt";

    private Pokedex pokedex;
    private Favorites favorites;
    private Search search;
    private Scanner input;

    public DexApp() {
        input = new Scanner(System.in);
        pokedex = makeSampleDex();
        favorites = new Favorites();
        search = new Search(pokedex);
    }

    public static void main(String[] args) {
        DexApp app = new DexApp();
        app.run();
    }

    /** Keeps showing the menu until the user chooses Exit. */
    public void run() {
        System.out.println("=== Welcome to the Pokedex ===");
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");
            System.out.println();
            if (choice == 1) {
                pokedex.displayAll();
            } else if (choice == 2) {
                searchByName();
            } else if (choice == 3) {
                searchByNumber();
            } else if (choice == 4) {
                searchByType();
            } else if (choice == 5) {
                addFavorite();
            } else if (choice == 6) {
                removeFavorite();
            } else if (choice == 7) {
                favorites.displayFavorites();
            } else if (choice == 8) {
                addNewPokemon();
            } else if (choice == 9) {
                editEntry();
            } else if (choice == 10) {
                removeEntry();
            } else if (choice == 11) {
                saveDex();
            } else if (choice == 12) {
                loadDex();
            } else if (choice == 0) {
                running = false;
            } else {
                System.out.println("That is not a menu option.");
            }
        }
        System.out.println("Goodbye, Trainer!");
    }

    public void showMenu() {
        System.out.println();
        System.out.println("---------------- MENU ----------------");
        System.out.println(" 1. Browse all Pokemon");
        System.out.println(" 2. Search by name");
        System.out.println(" 3. Search by number");
        System.out.println(" 4. Search by type");
        System.out.println(" 5. Add a favorite");
        System.out.println(" 6. Remove a favorite");
        System.out.println(" 7. View favorites");
        System.out.println(" 8. Add a new Pokemon");
        System.out.println(" 9. Edit a Pokemon");
        System.out.println("10. Remove a Pokemon");
        System.out.println("11. Save Pokedex");
        System.out.println("12. Load Pokedex");
        System.out.println(" 0. Exit");
        System.out.println("--------------------------------------");
    }

    /** Builds a starter Pokedex so the program has data right away. */
    public Pokedex makeSampleDex() {
        Pokedex dex = new Pokedex();
        dex.addPokemon(new Pokemon("Bulbasaur", 1, "Grass/Poison", "Overgrow", 45, 49, 49, "Evolves into Ivysaur"));
        dex.addPokemon(new Pokemon("Charmander", 4, "Fire", "Blaze", 39, 52, 43, "Evolves into Charmeleon"));
        dex.addPokemon(new Pokemon("Squirtle", 7, "Water", "Torrent", 44, 48, 65, "Evolves into Wartortle"));
        dex.addPokemon(new Pokemon("Pikachu", 25, "Electric", "Static", 35, 55, 40, "Evolves into Raichu"));
        dex.addPokemon(new Pokemon("Jigglypuff", 39, "Normal/Fairy", "Cute Charm", 115, 45, 20, "Evolves into Wigglytuff"));
        dex.addPokemon(new Pokemon("Gengar", 94, "Ghost/Poison", "Cursed Body", 60, 65, 60, "Final form (from Haunter)"));
        dex.addPokemon(new Pokemon("Eevee", 133, "Normal", "Run Away", 55, 55, 50, "Evolves into many forms"));
        dex.addPokemon(new Pokemon("Snorlax", 143, "Normal", "Immunity", 160, 110, 65, "No evolution"));
        dex.addPokemon(new Pokemon("Dragonite", 149, "Dragon/Flying", "Inner Focus", 91, 134, 95, "Final form (from Dragonair)"));
        dex.addPokemon(new Pokemon("Mewtwo", 150, "Psychic", "Pressure", 106, 110, 90, "No evolution"));
        return dex;
    }

    // ---------- Menu actions ----------

    private void searchByName() {
        System.out.print("Enter a name: ");
        String name = input.nextLine();
        Pokemon p = search.byName(name);
        if (p == null) {
            System.out.println("No Pokemon named \"" + name.trim() + "\" was found.");
        } else {
            p.displayInfo();
        }
    }

    private void searchByNumber() {
        int number = readInt("Enter a Pokedex number: ");
        Pokemon p = search.byNumber(number);
        if (p == null) {
            System.out.println("No Pokemon with number " + number + " was found.");
        } else {
            p.displayInfo();
        }
    }

    private void searchByType() {
        System.out.print("Enter a type (for example Fire): ");
        String type = input.nextLine();
        ArrayList<Pokemon> results = search.byType(type);
        if (results.isEmpty()) {
            System.out.println("No Pokemon of type \"" + type.trim() + "\" were found.");
        } else {
            for (int i = 0; i < results.size(); i++) {
                results.get(i).displayInfo();
            }
            System.out.println(results.size() + " Pokemon found.");
        }
    }

    private void addFavorite() {
        System.out.print("Name of the Pokemon to favorite: ");
        Pokemon p = pokedex.findPokemon(input.nextLine());
        if (p == null) {
            System.out.println("That Pokemon is not in the Pokedex.");
        } else if (favorites.addFavorite(p)) {
            System.out.println(p.getName() + " was added to your favorites.");
        } else {
            System.out.println(p.getName() + " is already a favorite.");
        }
    }

    private void removeFavorite() {
        System.out.print("Name of the Pokemon to un-favorite: ");
        Pokemon p = pokedex.findPokemon(input.nextLine());
        if (p == null) {
            System.out.println("That Pokemon is not in the Pokedex.");
        } else if (favorites.removeFavorite(p)) {
            System.out.println(p.getName() + " was removed from your favorites.");
        } else {
            System.out.println(p.getName() + " was not a favorite.");
        }
    }

    private void addNewPokemon() {
        int number = readInt("Pokedex number: ");
        if (pokedex.findByNumber(number) != null) {
            System.out.println("Number " + number + " is already used.");
            return;
        }
        System.out.print("Name: ");
        String name = input.nextLine().trim();
        if (name.equals("")) {
            System.out.println("A Pokemon needs a name.");
            return;
        }
        System.out.print("Type: ");
        String type = input.nextLine();
        System.out.print("Ability: ");
        String ability = input.nextLine();
        int hp = readInt("HP: ");
        int attack = readInt("Attack: ");
        int defense = readInt("Defense: ");
        System.out.print("Evolution info: ");
        String evolution = input.nextLine();

        Pokemon p = new Pokemon(name, number, type, ability, hp, attack, defense, evolution);
        pokedex.addPokemon(p);
        System.out.println(name + " was added to the Pokedex.");
    }

    /** Finds a Pokemon by name, then lets the Pokemon edit itself. */
    public void editEntry() {
        System.out.print("Name of the Pokemon to edit: ");
        Pokemon p = pokedex.findPokemon(input.nextLine());
        if (p == null) {
            System.out.println("That Pokemon is not in the Pokedex.");
        } else {
            p.edit(input);
        }
    }

    private void removeEntry() {
        int number = readInt("Pokedex number of the Pokemon to remove: ");
        Pokemon removed = pokedex.removePokemon(number);
        if (removed == null) {
            System.out.println("No Pokemon with number " + number + " was found.");
        } else {
            favorites.removeFavorite(removed);
            System.out.println(removed.getName() + " was removed from the Pokedex.");
        }
    }

    private void saveDex() {
        if (pokedex.save(SAVE_FILE)) {
            System.out.println("Saved " + pokedex.size() + " Pokemon to " + SAVE_FILE + ".");
        } else {
            System.out.println("Sorry, the file could not be saved.");
        }
    }

    private void loadDex() {
        int count = pokedex.load(SAVE_FILE);
        if (count == -1) {
            System.out.println("No save file named " + SAVE_FILE + " was found. Save first!");
        } else {
            favorites.rebuild(pokedex);
            System.out.println("Loaded " + count + " Pokemon from " + SAVE_FILE + ".");
        }
    }

    // ---------- Helper ----------

    /** Keeps asking until the user types a whole number. */
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}
