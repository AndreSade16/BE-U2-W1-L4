package andreasaderi.L4.services;

import andreasaderi.L4.entities.Pizza;
import andreasaderi.L4.entities.Topping;
import andreasaderi.L4.exceptions.PizzaAlreadyExistsByName;
import andreasaderi.L4.repositories.PizzaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PizzaService {

    private final PizzaRepository pizzaRepository;
    private final ToppingService toppingService;

    public PizzaService(PizzaRepository pizzaRepository, ToppingService toppingService) {
        this.pizzaRepository = pizzaRepository;
        this.toppingService = toppingService;
    }

    public void saveNewPizza(String name, List<String> toppingsNames) {
        if (!toppingService.existsByNameIn(toppingsNames)) throw new RuntimeException("Topping non trovato");
        if (pizzaRepository.findByNameIgnoreCase(name).isPresent()) throw new PizzaAlreadyExistsByName(name);
        Set<String> noDuplicatesNames = toppingsNames.stream()
                .map(String::toLowerCase)
                .collect(Collectors.toSet());
        List<Topping> toppings = toppingService.findByNameIgnoreCase(noDuplicatesNames);
        Pizza newPizza = new Pizza(name, toppings);
        pizzaRepository.save(newPizza);
    }


}
