public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        Microbe m1 = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe d1 = m1.divide();
        check("divide splits energy in half", m1.getEnergy() == 45 && d1 != null && d1.getEnergy() == 45);
        check("daughter generation and name", d1.getGeneration() == 2 && d1.getName().equals("Bob-g2"));

        PetriDish dish = new PetriDish("Lab", 5);
        dish.add(m1);
        dish.add(d1);
        check("dish count and alive", dish.getCount() == 2 && dish.countAlive() == 2);

        Microbe edge = new Microbe("Edge", "Test", 80, 0.5);
        check("energy 80 can divide", edge.canDivide());

        Microbe zero = new Microbe("Zero", "Test", 0, 10.0);
        check("energy 0 starts alive", zero.isAlive());
        zero.live();
        check("energy 0 dies on first live()", !zero.isAlive() && zero.getEnergy() == 0);

        Microbe full = new Microbe("Full", "Test", 90, 1.0);
        full.eat(Integer.MAX_VALUE);
        check("energy capped at 100 without overflow", full.getEnergy() == 100);

        Microbe bad = new Microbe("   ", null, -10, Double.NaN);
        boolean defaultsOk = bad.getName().equals("microbe") && bad.getSpecies().equals("unknown")
                && bad.getEnergy() == 50 && bad.getSize() == 1.0;
        check("invalid constructor defaults", defaultsOk);

        check("setName rejects blank", !bad.setName("  ") && bad.getName().equals("microbe"));
        check("setSize rejects out of bounds", !bad.setSize(15.0) && bad.getSize() == 1.0);
        check("eat rejects negative food", !bad.eat(-5) && bad.getEnergy() == 50);

        PetriDish badDish = new PetriDish("", 0);
        check("dish invalid capacity defaults to 10", badDish.getLabel().equals("dish") && badDish.getCapacity() == 10);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}