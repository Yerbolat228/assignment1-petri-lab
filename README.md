# Petri Lab

## About
This is a Java console program that simulates microbes growing in a Petri dish. Each microbe eats food, loses energy every tick depending on its size, divides when it has enough energy, and dies when the energy reaches 0.

The Microbe class stores one microbe. The PetriDish class keeps all microbes in an array and runs the simulation tick by tick. All fields are private, and the values are checked so a microbe can't get wrong data (for example negative energy or an empty name).

## How to run
Open a terminal in the project folder (Java 17 or newer):

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

Main runs the simulation and PetriTests runs my tests.