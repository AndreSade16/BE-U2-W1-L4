package andreasaderi.L4.services;

import andreasaderi.L4.entities.Drink;
import andreasaderi.L4.exceptions.DrinkAlreadyExists;
import andreasaderi.L4.repositories.DrinkRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class DrinkService {

    private final DrinkRepository drinkRepository;

    public DrinkService(DrinkRepository drinkRepository) {
        this.drinkRepository = drinkRepository;
    }

    public void saveNewDrink(String name, int calories, double price, double capacity) {
        Drink newDrink = new Drink(name, calories, price, capacity);
        if (drinkRepository.existsByNameIgnoreCaseAndCapacity(newDrink.getName(), newDrink.getCapacity()))
            throw new DrinkAlreadyExists(name, capacity);
        drinkRepository.save(newDrink);
        log.info("Il drink {} con capacity {} è stato salvato correttamente", name, capacity);
    }
}
