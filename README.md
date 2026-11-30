# Pokédex System

**Author:** Benicio Quinones — CS121 Final Project
**Language:** Java

A console Pokédex that lets a user store, view, search, organize, edit, save, and load Pokémon information. The project shows Object-Oriented Programming, abstract data types, and data structures.

---

## Quick Start

Requirements: Java JDK 11 or newer (`javac` and `java`) and `make`.

```
make          # compile
make run      # compile and run the program
make clean    # delete compiled files
```

No special libraries are needed. There is no login system, so there are no admin credentials. Everyone uses the same menu.

---

## Files

| File | Purpose |
|------|---------|
| `src/DexEntry.java` | Interface: `displayInfo`, `matchesSearch`, `edit` |
| `src/Pokemon.java` | One Pokémon's data; implements `DexEntry` |
| `src/Pokedex.java` | Collection of Pokémon (ArrayList + HashMap), save/load |
| `src/Search.java` | Search by name, number, or type |
| `src/Favorites.java` | The user's favorites list |
| `src/DexApp.java` | `main`, menu, user input |
| `Makefile` | `make`, `make run`, `make clean` |

---

## UML Class Diagram

```mermaid
classDiagram
    class DexEntry {
        <<interface>>
        +displayInfo() void
        +matchesSearch(String term) boolean
        +edit(Scanner input) void
    }
    class Pokemon {
        -name : String
        -pokedexNum : int
        -type : String
        -ability : String
        -hp : int
        -attack : int
        -defense : int
        -evolution : String
        -favorite : boolean
        +Pokemon(...)
        +displayInfo() void
        +matchesSearch(String term) boolean
        +edit(Scanner input) void
        +getName() String
        +getPokedexNum() int
        +getType() String
        +isFavorite() boolean
        +setFavorite(boolean) void
        +toFileString() String
        +fromFileString(String) Pokemon
    }
    class Pokedex {
        -pokemonList : ArrayList~DexEntry~
        -pokemonMap : HashMap~Integer, Pokemon~
        +addPokemon(Pokemon) boolean
        +removePokemon(int) Pokemon
        +findPokemon(String) Pokemon
        +findByNumber(int) Pokemon
        +displayAll() void
        +getAllEntries() ArrayList~DexEntry~
        +save(String) boolean
        +load(String) int
    }
    class Search {
        -pokedex : Pokedex
        +Search(Pokedex)
        +byName(String) Pokemon
        +byNumber(int) Pokemon
        +byType(String) ArrayList~Pokemon~
    }
    class Favorites {
        -favoriteList : ArrayList~Pokemon~
        +addFavorite(Pokemon) boolean
        +removeFavorite(Pokemon) boolean
        +displayFavorites() void
        +rebuild(Pokedex) void
    }
    class DexApp {
        -pokedex : Pokedex
        -favorites : Favorites
        -search : Search
        +main(String[]) void
        +run() void
        +showMenu() void
        +makeSampleDex() Pokedex
        +editEntry() void
    }
    DexEntry <|.. Pokemon : implements
    Pokedex o-- Pokemon : aggregation
    Search --> Pokedex : uses
    Favorites o-- Pokemon : aggregation
    DexApp --> Pokedex
    DexApp --> Search
    DexApp --> Favorites
```

*Small changes from my hand-drawn UML:* `matchesSearch` takes the search text, `edit` takes the `Scanner` (so the whole program shares one Scanner), the `Dextop` class is named `DexApp` (as in my proposal), and `DexApp` also holds the `Search` object.

---

## OOP Concepts Used

- **Inheritance** — `Pokemon` implements the `DexEntry` interface and must write its three methods.
- **Encapsulation** — every field in `Pokemon` is `private`; other classes use getters/setters.
- **Polymorphism** — `Pokedex.displayAll()` loops over `DexEntry` objects and calls `displayInfo()` without caring about the exact class.
- **Abstraction** — `DexEntry` defines *what* an entry can do, not *how*.
- **Aggregation** — `Pokedex` and `Favorites` hold references to `Pokemon` objects. A Pokémon in `Favorites` is the same object that is in the `Pokedex`.

---

## Data Structures

| Structure | Where | Why |
|-----------|-------|-----|
| `ArrayList<DexEntry>` | `Pokedex.pokemonList` | Keeps entries in order; easy to loop through for display and name/type search |
| `HashMap<Integer, Pokemon>` | `Pokedex.pokemonMap` | Finds a Pokémon by number instantly; also stops duplicate numbers |
| `ArrayList<Pokemon>` | `Favorites.favoriteList` | Simple list of favorites |

(`LinkedList` was listed as a possibility in my proposal, but the ArrayList and HashMap cover every need, so I kept the design simple.)

---

## Algorithm Summary (non-obvious methods)

**`Pokedex.addPokemon(p)`** — Check the HashMap for the Pokémon's number. If it is already there, return `false`. Otherwise add `p` to both the ArrayList and the HashMap so the two always match.

**`Pokedex.removePokemon(number)`** — Look up the Pokémon in the HashMap. If missing, return `null`. Otherwise remove it from both the list and the map and return it.

**`Pokedex.findPokemon(name)`** — Loop through the ArrayList from start to end. Return the first Pokémon whose name equals the text (ignoring upper/lower case). Return `null` if the loop ends. (Linear search.)

**`Pokedex.findByNumber(number)`** — One HashMap `get`. No looping.

**`Search.byType(type)`** — Make an empty results list. Loop through every Pokémon; if its type text contains the search text (ignoring case), add it to the results. So "poison" finds both "Grass/Poison" and "Ghost/Poison".

**`Pokemon.matchesSearch(term)`** — Lowercase the term. Return `true` if it appears in the name, appears in the type, or equals the Pokédex number. Empty text never matches.

**`Pokemon.edit(input)`** — For each field, show the current value in brackets and read a line. If the user just presses Enter, keep the old value; otherwise replace it. For number fields, a non-number keeps the old value. The Pokédex number cannot be edited because it is the HashMap key.

**`Pokedex.save(filename)`** — Open a `PrintWriter`. Loop through the list and write `p.toFileString()`, one Pokémon per line, with fields separated by `|`.

**`Pokedex.load(filename)`** — Try to open the file (return `-1` if not found). Clear the list and map. For each line, call `Pokemon.fromFileString(line)`, which splits the line on `|`, checks there are 9 parts, and converts the numbers. Bad lines are skipped. Good Pokémon are added with `addPokemon`.

**`Favorites.rebuild(pokedex)`** — After a load, clear the favorites list and add every Pokémon whose `favorite` flag is `true`.

---

## Use-Case Analysis

**Users:** Pokémon fans, students, and anyone who wants a small personal encyclopedia.

| Who | Goal | How |
|-----|------|-----|
| Fan browsing | See all Pokémon | Menu 1 |
| Player looking something up | Find one Pokémon | Menu 2 (name) or 3 (number) |
| Team builder | Find all Pokémon of a type | Menu 4 |
| Collector | Keep a list of favorites | Menu 5, 6, 7 |
| Data keeper | Add a missing Pokémon or fix stats | Menu 8, 9 |
| Data keeper | Delete an entry | Menu 10 |
| Anyone | Keep data between sessions | Menu 11 (save), 12 (load) |

---

## Menu Guide

```
 1. Browse all Pokemon      7. View favorites
 2. Search by name          8. Add a new Pokemon
 3. Search by number        9. Edit a Pokemon
 4. Search by type         10. Remove a Pokemon
 5. Add a favorite         11. Save Pokedex
 6. Remove a favorite      12. Load Pokedex
 0. Exit
```

The program starts with 10 sample Pokémon built by `makeSampleDex()`. **Save** writes to `pokedex.txt` in the folder you run the program from; **Load** reads it back (including which Pokémon are favorites).

---

## Special Notes

- Input is checked: typing letters where a number is expected just asks again.
- Pokédex numbers must be unique.
- The `|` character is replaced with `/` in text fields because `|` is used in the save file.
- Removing a Pokémon also removes it from favorites.

---

## Milestones

- [x] UML approved
- [x] DexEntry interface and Pokemon class
- [x] Create sample Pokédex
- [x] Display Pokémon entries
- [x] Search by name and number
- [x] Search by type
- [x] Favorites system
- [x] Add and edit Pokémon entries
- [x] Remove Pokémon entries
- [x] Save Pokédex
- [x] Load Pokédex
