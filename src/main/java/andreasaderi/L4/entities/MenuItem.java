package andreasaderi.L4.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class MenuItem {
    @Id
    @GeneratedValue
    protected UUID id;
    protected double price;
    protected int calories;

    public MenuItem(double price, int calories) {
        this.price = price;
        this.calories = calories;
    }
}
