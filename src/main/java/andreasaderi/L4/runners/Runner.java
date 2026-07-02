package andreasaderi.L4.runners;

import andreasaderi.L4.exceptions.DrinkAlreadyExists;
import andreasaderi.L4.exceptions.ToppingNameAlreadyInUseException;
import andreasaderi.L4.services.DrinkService;
import andreasaderi.L4.services.PizzaService;
import andreasaderi.L4.services.ToppingService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Runner implements CommandLineRunner {

    private PizzaService pizzaService;
    private DrinkService drinkService;
    private ToppingService toppingService;

    public Runner(PizzaService pizzaService, DrinkService drinkService, ToppingService toppingService) {
        this.pizzaService = pizzaService;
        this.drinkService = drinkService;
        this.toppingService = toppingService;
    }

    @Override
    public void run(String... args) throws Exception {
        try {
            drinkService.saveNewDrink("Lemonade", 150, 3.50, 0.33);
        } catch (DrinkAlreadyExists ex) {
            System.out.println(ex.getMessage());
        }
        try {
            toppingService.saveNewTopping("Salami", 200, 0.99);
        } catch (ToppingNameAlreadyInUseException ex) {
            System.out.println(ex.getMessage());
        }
        try {
            pizzaService.saveNewPizza("Hawaiian", List.of());
        } catch (ToppingNameAlreadyInUseException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
