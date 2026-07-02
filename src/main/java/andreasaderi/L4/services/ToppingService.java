package andreasaderi.L4.services;

import andreasaderi.L4.entities.Topping;
import andreasaderi.L4.exceptions.ToppingNameAlreadyInUseException;
import andreasaderi.L4.repositories.ToppingRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@Slf4j
public class ToppingService {
    private final ToppingRepository toppingRepository;

    public ToppingService(ToppingRepository toppingRepository) {
        this.toppingRepository = toppingRepository;
    }

    public void saveNewTopping(String name, int calories, double price) {
        if (toppingRepository.existsByName(name)) throw new ToppingNameAlreadyInUseException(name);
        Topping newTopping = new Topping(name, calories, price);
        toppingRepository.save(newTopping);
        log.info("Il topping {} è stato aggiunto con successo.", name);
    }

    public boolean existsByNameIn(List<String> names) {
        return toppingRepository.existsByNameIn(names);
    }

    public List<Topping> findByNameIgnoreCase(Set<String> names) {
        List<Topping> result = toppingRepository.findByNameInIgnoreCase(names);
        if (result.size() < names.size()) throw new RuntimeException("Qualche topping non è stato trovato");
        return result;
    }

}
