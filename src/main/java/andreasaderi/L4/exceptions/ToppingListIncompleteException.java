package andreasaderi.L4.exceptions;

import java.util.Set;

public class ToppingListIncompleteException extends RuntimeException {
    public ToppingListIncompleteException(Set missing) {
        super("I topping mancanti sono: " + missing);
    }
}
