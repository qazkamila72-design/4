import java.util.List;

public class Main {
    public static void main(String[] args) {
        MenuService service = new MenuService();
        List<Meal> dailyMenu = service.getDailyMenu();

        System.out.println("=================================");
        System.out.println("       МЕКТЕП АСХАНАСЫ");
        System.out.println("=================================");
        System.out.println("Санаттар: " + MealCategory.SOUP + ", " + MealCategory.SALAD + ", " + MealCategory.DRINK);
        System.out.println("\n--- БҮГІНГІ МӘЗІР ---");

        int index = 1;
        for (Meal meal : dailyMenu) {
            System.out.println(index++ + ". " + meal.getName() + " — " + meal.getPrice() + " тг | Аллергендер: " + meal.getAllergenList());
        }

        List<Meal> soups = service.filterByCategory(dailyMenu, MealCategory.SOUP.name());
        System.out.println("\nSOUP санаты бойынша сүзгі: " + soups.size() + " тағам");
        System.out.println("Қолжетімді (stock=10, hour=12): " + service.isAvailable(10, 12));
        System.out.println("Қолжетімді (stock=10, hour=20): " + service.isAvailable(10, 20));
    }
}
