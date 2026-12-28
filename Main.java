
public class Main {
    public static void main(String[] args) {
        Meal meal = new Meal("Сорпа", 800);

        System.out.println("Мектеп асханасы");
        System.out.println("Тағам: " + meal.getName());
        System.out.println("Бағасы: " + meal.getPrice() + " тг");

        MenuService service = new MenuService();

        System.out.println("Қолжетімді: "
                + service.isAvailable(10, 12));
    }
}
