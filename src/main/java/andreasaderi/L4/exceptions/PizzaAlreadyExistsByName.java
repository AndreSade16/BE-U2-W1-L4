package andreasaderi.L4.exceptions;

public class PizzaAlreadyExistsByName extends RuntimeException {
    public PizzaAlreadyExistsByName(String name) {
        super("A pizza with named " + name + " already exists.");
    }
}
