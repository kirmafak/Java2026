import java.util.HashMap;

public class Restaurant {

    private HashMap<String, Order> orders = new HashMap<>();

    public boolean addOrder(Order order) {
        if (orders.containsKey(order.getOrderNumber())) {
            return false;
        }
        orders.put(order.getOrderNumber(), order);
        return true;
    }

    public boolean removeOrder(String orderNumber) {
        return orders.remove(orderNumber) != null;
    }

    public Order findOrder(String orderNumber) {
        return orders.get(orderNumber);
    }

    public void printAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("Замовлень немає.");
            return;
        }
        for (Order order : orders.values()) {
            System.out.println(order);
        }
    }
}
