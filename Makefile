# Pokedex Makefile
# make        -> compile
# make run    -> compile and run
# make clean  -> delete compiled files

SRC = src/*.java
OUT = out

all:
	mkdir -p $(OUT)
	javac -d $(OUT) $(SRC)

run: all
	java -cp $(OUT) DexApp

clean:
	rm -rf $(OUT)
