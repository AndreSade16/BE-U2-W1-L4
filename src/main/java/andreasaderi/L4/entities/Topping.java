package andreasaderi.L4.entities;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;


@Getter
@ToString
@Entity
@NoArgsConstructor
public class Topping extends MenuItem {
    private String name;

    public Topping(String name, int calories, double price) {
        super(price, calories);
        this.name = name;
    }


    public String printTopping() {
        return Character.toUpperCase(name.charAt(0)) + name.substring(1) +
                ", calories=" + calories +
                ", price=" + price;
    }
}
