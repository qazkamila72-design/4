import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class MenuService {

    public List<Meal> getDailyMenu() {
        List<Meal> menu = new ArrayList<>();
        menu.add(new Meal("Сорпа", new BigDecimal("800"), List.of("Глютен")));
        menu.add(new Meal("Салат", new BigDecimal("500"), List.of()));
        menu.add(new Meal("Шырын", new BigDecimal("300"), List.of()));
        return menu;
    }

    public List<Meal> filterByCategory(List<Meal> meals, String categoryName) {
        List<Meal> result = new ArrayList<>();
        if (meals == null || categoryName == null) {
            return result;
        }
        String normalized = categoryName.trim().toUpperCase();
        for (Meal meal : meals) {
            String mealName = meal.getName().toLowerCase();
            if ("SOUP".equals(normalized) && mealName.contains("сорпа")) {
                result.add(meal);
            } else if ("SALAD".equals(normalized) && mealName.contains("салат")) {
                result.add(meal);
            } else if ("DRINK".equals(normalized) && (mealName.contains("шырын") || mealName.contains("сусын"))) {
                result.add(meal);
            } else if ("OTHER".equals(normalized)) {
                result.add(meal);
            }
        }
        return result;
    }
  HEAD
 public boolean isAvailable(int stock, int currentHour) {
        return stock > 0 && currentHour >= 8 && currentHour <= 17;

public boolean isAvailable(int stock, int currentHour) {
        return stock > 0 && currentHour >= 8 && currentHour <= 17;
    }
}