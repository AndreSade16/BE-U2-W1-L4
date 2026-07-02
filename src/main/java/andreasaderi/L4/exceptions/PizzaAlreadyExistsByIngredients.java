package andreasaderi.L4.exceptions;

public class PizzaAlreadyExistsByIngredients extends RuntimeException {
    public PizzaAlreadyExistsByIngredients(String message) {
        super(message);
    }
}
