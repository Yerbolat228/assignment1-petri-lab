public class PetriTests {
    private static int passed = 0, failed = 0;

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
        // 1. Normal cases
        Microbe m1 = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe d1 = m1.divide();
        check("divide splits energy in half", m1.getEnergy() == 45 && d1 != null && d1.getEnergy() == 45);
        check("daughter generation and name", d1.getGeneration() == 2 && d1.getName().equals("Bob-g2"));

        PetriDish dish = new PetriDish("Lab", 5);
        dish.add(m1);
        dish.add(d1);
        check("dish count and alive", dish.getCount() == 2 && dish.countAlive() == 2);

        // 2. Boundary cases
        Microbe mBoundary = new Microbe("Edge", "Test", 80, 0.5);
        check("energy 80 can divide", mBoundary.canDivide());

        Microbe mZero = new Microbe("Zero", "Test", 0, 10.0);
        check("energy 0 starts alive", mZero.isAlive());
        mZero.live();
        check("energy 0 dies on first live()", !mZero.isAlive() && mZero.getEnergy() == 0);

        Microbe mCap = new Microbe("Full", "Test", 90, 1.0);
        mCap.eat(Integer.MAX_VALUE);
        check("energy capped at 100 without overflow", mCap.getEnergy() == 100);

        // 3. Invalid cases
        Microbe mInvalid = new Microbe("   ", null, -10, Double.NaN);
        check("invalid constructor defaults",
                mInvalid.getName().equals("microbe") &&
                        mInvalid.getSpecies().equals("unknown") &&
                        mInvalid.getEnergy() == 50 &&
                        mInvalid.getSize() == 1.0);

        check("setName rejects blank", !mInvalid.setName("  ") && mInvalid.getName().equals("microbe"));
        check("setSize rejects out of bounds", !mInvalid.setSize(15.0) && mInvalid.getSize() == 1.0);
        check("eat rejects negative food", !mInvalid.eat(-5) && mInvalid.getEnergy() == 50);

        PetriDish badDish = new PetriDish("", 0);
        check("dish invalid capacity defaults to 10", badDish.getLabel().equals("dish") && badDish.getCapacity() == 10);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}