# Petri Lab

## 1. About

This is a Java console program that simulates microbes growing in a Petri dish. Each microbe eats food, loses energy every tick depending on its size, divides when it has enough energy (80 or more), and dies when the energy reaches 0.

The `Microbe` class stores one microbe. The `PetriDish` class keeps all microbes in an array and runs the simulation tick by tick. It can also count the living microbes, find the strongest one, count the average energy, and remove the dead ones. All fields are private and the values are checked, so a microbe can't get wrong data (for example, negative energy or an empty name).

## 2. How to compile and run

Open a terminal in the project folder (Java 17 or newer):

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```
Main runs the simulation and PetriTests runs my tests.
## 3. Screenshots
Output of Main:![Main output](docs/screenshots/main.jpg)
All tests passing:![Tests](docs/screenshots/tests.jpg)
Class diagram:![Class diagram](docs/classes.png)
## 4. Questions

**Why is there no setter for species, energy and generation?**

`species` is `final` because a microbe can't turn into another species. `energy` and `generation` have rules, so they can only be changed by the methods that follow these rules: `eat()` (energy can't go over 100), `live()` (energy goes down and the microbe dies at 0), and `divide()` (energy is cut in half and the generation goes up by 1). If there was a setter, anyone could set energy to 500 or change the generation and break these rules.

**Why does `tick()` save the count before the loops, even though a daughter could not divide in its first tick anyway?**

New microbes are added to the same array while the loop is going. If I use `count` directly, the loop would also go through the new daughters. A daughter has energy 50 or less, so it really can't divide in that tick, but it would still call `live()` and lose energy right after it was born, so it would live one extra tick. Also, the code would work only because of this energy rule, and if someone changes the rule it would break. With `before = count`, only the microbes that were in the dish at the start of the tick are used.

**One bug I met and how I fixed it**

In `eat()`, I first wrote `energy += food`. With a very big food value (`Integer.MAX_VALUE`), the number overflows and the energy becomes negative. The test `"energy capped at 100 without overflow"` showed it. I fixed it by checking `food >= 100 - energy` before adding.

## 5. AI use

Tool: Gemini (Google).

What for: Minimal use — I only used it to review my code and check for mistakes.

Files it touched: None directly (used only for code review and error checking).