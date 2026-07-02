package andreasaderi.L4.repositories;

import andreasaderi.L4.entities.Topping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface ToppingRepository extends JpaRepository<Topping, UUID> {
    boolean existsByName(String name);

    boolean existsByNameIn(List<String> names);

    List<Topping> findByNameInIgnoreCase(Collection<String> names);
}
