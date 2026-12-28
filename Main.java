import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Meal meal = new Meal("Сорпа", new BigDecimal("800"), List.of("Глютен"));

        System.out.println("Мектеп асханасы");
        System.out.println("Тағам: " + meal.getName());
        System.out.println("Бағасы: " + meal.getPrice() + " тг");
        System.out.println("Аллергендер: " + meal.getAllergenList());

        MenuService service = new MenuService();
        System.out.println("Қолжетімді: " + service.isAvailable(10, 12));
    }
}