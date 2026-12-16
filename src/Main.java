public class    Main {
    public static void main(String[] args) {
        Microbe bad = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid microbe: " + bad);
        System.out.println("----------");
        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Ilya", "E.coli", 70, 1.0));
        dish.add(new Microbe("Yerbolat", "E.coli", 85, 1.2));
        dish.add(new Microbe("Nurzhan", "Bacillus", 40, 5.0));
        dish.add(new Microbe("Rauan", "Coccus", 60, 0.5));
        dish.add(new Microbe("Amir", "Bacillus", 75, 2.0));
        dish.add(bad);
        dish.printReport();
        for (int i = 1; i <= 8; i++) {
            System.out.println("\n      Tick " + i);
            if (i <= 2) {
                dish.feedAll(25);
            }
            dish.tick();
            dish.printReport();
            if (i == 5) {
                int removed = dish.removeDead();
                System.out.println("Removed dead microbes: " + removed);
            }
        }
        System.out.println("\n        FINAL SUMMARY");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}