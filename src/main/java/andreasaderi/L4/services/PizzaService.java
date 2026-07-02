package andreasaderi.L4.services;

import andreasaderi.L4.entities.Pizza;
import andreasaderi.L4.exceptions.PizzaAlreadyExistsByIngredients;
import andreasaderi.L4.exceptions.PizzaAlreadyExistsByName;
import andreasaderi.L4.repositories.PizzaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PizzaService {

    private final PizzaRepository pizzaRepository;

    public PizzaService(PizzaRepository pizzaRepository) {
        this.pizzaRepository = pizzaRepository;
    }

    public void saveNewPizza(String name, List<String> toppingsNames) {

        if (pizzaRepository.findByIngredients(toppings).isPresent())
            throw new PizzaAlreadyExistsByIngredients("A pizza with these ingredients already exists.");
        if (pizzaRepository.findByNameIgnoreCase(name).isPresent()) throw new PizzaAlreadyExistsByName(name);
        Pizza newPizza = new Pizza(name, toppings);
        pizzaRepository.save(newPizza);
    }


}
