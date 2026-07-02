package andreasaderi.L4.entities;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Entity
@NoArgsConstructor
public class Drink extends MenuItem {
    private String name;
    private double capacity;

    public Drink(String name, int calories, double price, double capacity) {
        super(price, calories);
        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return name + "(" + capacity + "l), " +
                "calories=" + calories +
                ", price=" + price;
    }
}
