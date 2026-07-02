package andreasaderi.L4.exceptions;

public class DrinkAlreadyExists extends RuntimeException {
    public DrinkAlreadyExists(String name, double capacity) {
        super("Il drink " + name + " con capacity " + capacity + " esiste già.");
    }
}
