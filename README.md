# Pokédex System

Benicio Quinones CS121 Final Project
Java

A Pokédex that lets a user store, view, search, organize, edit, save, and load Pokémon information. The project shows Object-Oriented Programming, abstract data types, and data structures.

## Algorithm

Pokedex.addPokemon(p) — Check the HashMap for the Pokémon's number. If it is already there, return false. Otherwise add p to both the ArrayList and the HashMap so the two always match.

Pokedex.removePokemon(number) — Look up the Pokémon in the HashMap. If missing, return null. Otherwise remove it from both the list and the map and return it.

Pokedex.findPokemon(name) — Loop through the ArrayList from start to end. Return the first Pokémon whose name equals the text . Return null if the loop ends. 

Pokedex.findByNumber(number) — One HashMap get. No looping.

Search.byType(type) — Make an empty results list. Loop through every Pokémon; if its type text contains the search text, add it to the results. So "poison" finds both "Grass/Poison" and "Ghost/Poison".

Pokemon.matchesSearch(term) — Lowercase the term. Return true if it appears in the name, appears in the type, or equals the Pokédex number.

Pokemon.edit(input) — For each field, show the current value in brackets and read a line. If the user just presses Enter, keep the old value or replace it. For number fields, a non-number keeps the old value. 

Pokedex.save(filename) — Open a PrintWriter. Loop through the list and write p.toFileString(), one Pokémon per line, with fields separated by |.

Pokedex.load(filename) — Try to open the file (return -1 if not found). Clear the list and map. For each line, call Pokemon.fromFileString(line), which splits the line on |, checks there are 9 parts, and converts the numbers. Bad lines are skipped. Good Pokémon are added with addPokemon.

Favorites.rebuild(pokedex) — After a load, clear the favorites list and add every Pokémon whose favorite flag is true.