package andreasaderi.L4.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@ToString
@Entity
@NoArgsConstructor
public class Pizza extends MenuItem {
    private String name;
    @ManyToMany
    @JoinTable(
            name = "pizza_topping",
            joinColumns = @JoinColumn(name = "pizza_id"),
            inverseJoinColumns = @JoinColumn(name = "topping_id")
    )
    private List<Topping> ingredients;

    public Pizza(String name, List<Topping> toppings) {
        super(calculatePrice(toppings), calculateCalories(toppings));

        this.name = name;
        this.ingredients = new ArrayList<>(
                List.of(
                        new Topping("tomato", 0, 0),
                        new Topping("mozzarella", 0, 0)
                )
        );
        this.ingredients.addAll(toppings);
    }

    public static double calculatePrice(List<Topping> toppings) {
        return 4.99 + toppings.stream()
                .mapToDouble(MenuItem::getPrice)
                .sum();
    }

    public static int calculateCalories(List<Topping> toppings) {
        return 1104 + toppings.stream()
                .mapToInt(MenuItem::getCalories)
                .sum();
    }


    public String printPizza() {
        return "Pizza " + name +
                "(" + ingredients.stream().map(Topping::getName).collect(Collectors.joining(", ")) +
                ") calories:" + calories +
                ", price:" + price;
    }
}
