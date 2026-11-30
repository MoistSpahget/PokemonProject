import java.util.Scanner;

/**
 * DexEntry is the interface (the "contract") for anything that can live
 * in the Pokedex. Any class that implements it MUST write these methods.
 */
public interface DexEntry {

    /** Print all of the entry's information to the screen. */
    void displayInfo();

    /** Return true if this entry matches the search text. */
    boolean matchesSearch(String term);

    /** Let the user change the entry's information. */
    void edit(Scanner input);
}
