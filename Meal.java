import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Meal {
    private String name;
    private BigDecimal price;
    private List<String> allergenList;

    public Meal(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
        this.allergenList = new ArrayList<>();
    }

    public Meal(String name, BigDecimal price, List<String> allergenList) {
        this.name = name;
        this.price = price;
        this.allergenList = allergenList != null ? allergenList : new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public List<String> getAllergenList() {
        return allergenList;
    }

    public void addAllergen(String allergen) {
        if (allergen != null && !allergen.isBlank()) {
            allergenList.add(allergen);
        }
    }
}