import java.util.Scanner;

public interface DexEntry {

    void displayInfo();

    boolean matchesSearch(String term);

    void edit(Scanner input);
}
