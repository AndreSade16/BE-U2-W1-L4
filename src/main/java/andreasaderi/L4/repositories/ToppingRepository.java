package andreasaderi.L4.repositories;

import andreasaderi.L4.entities.Topping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ToppingRepository extends JpaRepository<Topping, UUID> {
    boolean existsByName(String name);

    List<Topping> findAllByNameIgnoreCase(List<String> names);
}
