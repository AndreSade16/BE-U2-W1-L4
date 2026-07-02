package andreasaderi.L4.repositories;

import andreasaderi.L4.entities.Pizza;
import andreasaderi.L4.entities.Topping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PizzaRepository extends JpaRepository<Pizza, UUID> {
    Optional<Pizza> findByIngredients(List<Topping> ingredients);

    Optional<Pizza> findByNameIgnoreCase(String name);
}
