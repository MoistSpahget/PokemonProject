import java.util.Scanner;

/**
 * Pokemon holds the information for ONE Pokemon.
 * All data members are private (encapsulation) and are reached through
 * public methods. Pokemon implements DexEntry.
 */
public class Pokemon implements DexEntry {

    // ---------- Private data members ----------
    private String name;
    private int pokedexNum;
    private String type;
    private String ability;
    private int hp;
    private int attack;
    private int defense;
    private String evolution;
    private boolean favorite;

    // ---------- Constructor ----------
    public Pokemon(String name, int pokedexNum, String type, String ability,
                   int hp, int attack, int defense, String evolution) {
        this.name = clean(name);
        this.pokedexNum = pokedexNum;
        this.type = clean(type);
        this.ability = clean(ability);
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
        this.evolution = clean(evolution);
        this.favorite = false;
    }

    // ---------- DexEntry methods ----------

    /** Prints a nicely formatted card for this Pokemon. */
    public void displayInfo() {
        System.out.println("----------------------------------");
        System.out.print("#" + pokedexNum + "  " + name);
        if (favorite) {
            System.out.print("  (*Favorite*)");
        }
        System.out.println();
        System.out.println("Type:      " + type);
        System.out.println("Ability:   " + ability);
        System.out.println("HP:        " + hp);
        System.out.println("Attack:    " + attack);
        System.out.println("Defense:   " + defense);
        System.out.println("Evolution: " + evolution);
        System.out.println("----------------------------------");
    }

    /** True if the term is in the name, matches the number, or is in the type. */
    public boolean matchesSearch(String term) {
        String t = term.trim().toLowerCase();
        if (t.equals("")) {
            return false;
        }
        if (name.toLowerCase().contains(t)) {
            return true;
        }
        if (type.toLowerCase().contains(t)) {
            return true;
        }
        if (String.valueOf(pokedexNum).equals(t)) {
            return true;
        }
        return false;
    }

    /** Lets the user change fields. Pressing Enter keeps the old value. */
    public void edit(Scanner input) {
        System.out.println("Editing " + name + " (press Enter to keep the current value)");

        System.out.print("Name [" + name + "]: ");
        String text = input.nextLine().trim();
        if (!text.equals("")) {
            name = clean(text);
        }

        System.out.print("Type [" + type + "]: ");
        text = input.nextLine().trim();
        if (!text.equals("")) {
            type = clean(text);
        }

        System.out.print("Ability [" + ability + "]: ");
        text = input.nextLine().trim();
        if (!text.equals("")) {
            ability = clean(text);
        }

        hp = askForNumber(input, "HP", hp);
        attack = askForNumber(input, "Attack", attack);
        defense = askForNumber(input, "Defense", defense);

        System.out.print("Evolution [" + evolution + "]: ");
        text = input.nextLine().trim();
        if (!text.equals("")) {
            evolution = clean(text);
        }

        System.out.println("Entry updated.");
    }

    // ---------- Getters and setters ----------
    public String getName() {
        return name;
    }

    public int getPokedexNum() {
        return pokedexNum;
    }

    public String getType() {
        return type;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    // ---------- Saving / loading helpers ----------

    /** Turns this Pokemon into one line of text for the save file. */
    public String toFileString() {
        return name + "|" + pokedexNum + "|" + type + "|" + ability + "|"
                + hp + "|" + attack + "|" + defense + "|" + evolution + "|" + favorite;
    }

    /** Builds a Pokemon from one line of the save file. Returns null if the line is bad. */
    public static Pokemon fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 9) {
            return null;
        }
        try {
            Pokemon p = new Pokemon(parts[0], Integer.parseInt(parts[1]), parts[2],
                    parts[3], Integer.parseInt(parts[4]), Integer.parseInt(parts[5]),
                    Integer.parseInt(parts[6]), parts[7]);
            p.setFavorite(parts[8].equals("true"));
            return p;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    // ---------- Private helpers ----------

    /** The save file uses | between fields, so we do not allow | inside the text. */
    private String clean(String text) {
        return text.replace("|", "/");
    }

    /** Asks for a whole number. Enter (or a bad number) keeps the old value. */
    private int askForNumber(Scanner input, String label, int current) {
        System.out.print(label + " [" + current + "]: ");
        String text = input.nextLine().trim();
        if (text.equals("")) {
            return current;
        }
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("Not a number, keeping " + current + ".");
            return current;
        }
    }
}
