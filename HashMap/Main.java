import java.util.Arrays;

public class Main{

    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();

        restaurant.addOrder(new Order("1", "Iван", Arrays.asList("Борщ", "Вареники")));
        restaurant.addOrder(new Order("2", "Андрiй", Arrays.asList("Стейк", "Салат Цезар")));

        System.out.println("Усi замовлення:");
        restaurant.printAllOrders();

        System.out.println("\nПошук замовлення №2");
        Order found = restaurant.findOrder("2");
        System.out.println((found != null) ? found : "Замовлення не знайдено.");

        System.out.println("\nВидалення замовлення №1");
        restaurant.removeOrder("1");

        System.out.println("\nУсi замовлення пiсля видалення");
        restaurant.printAllOrders();
    }
}
