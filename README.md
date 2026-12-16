# Petri Lab: Grow Your First Colony

## 1. Overview
This project is a Java console simulation of a microbial colony growing inside a Petri dish. It models individual microbes that consume food, burn energy based on their size, reproduce by division, and die when their energy reaches zero. The `PetriDish` class manages a fixed-capacity array of microbes, advancing simulation time tick by tick and tracking colony statistics. All class fields are strictly encapsulated with input validation to prevent invalid states.

## 2. How to Compile and Run
Open a terminal in the project root directory and run the following commands (requires Java 17 or newer):

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests