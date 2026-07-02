package andreasaderi.L4.exceptions;

public class ToppingNameAlreadyInUseException extends RuntimeException {
    public ToppingNameAlreadyInUseException(String name) {
        super("Il topping con nome " + name + " esiste già.");
    }
}
