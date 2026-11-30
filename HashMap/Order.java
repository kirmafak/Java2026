import java.util.ArrayList;
import java.util.List;

public class Order {

    private String orderNumber;
    private String customerName;
    private List<String> dishes;

    public Order(String number, String name, List<String> dishs) {
        orderNumber = number;
        customerName = name;
        dishes = new ArrayList<>(dishs); 
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<String> getDishes() {
        return dishes;
    }
    public String toString() {
        return "Замовлення №" + orderNumber + " | Клiєнт: " + customerName + " | Страви: " + String.join(", ", dishes);
    }
}