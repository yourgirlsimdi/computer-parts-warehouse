import java.util.Collection;
import java.util.TreeMap;

public class AllCustomerOrders {
    private final TreeMap<Integer, CustomerOrder> ordersMap = new TreeMap<>();

    /**
     * A method called getOrderNumbers
     * it returns all the keys in the Map as a List
     */
    public Collection<Integer> getOrderNumbers() {
        return ordersMap.keySet();
    }

    /**
     * A method called getOrders
     * it returns all the values in the Map as a collection
     * @return all the orders in the collection
     */
    public Collection<CustomerOrder> getOrders() {
        return ordersMap.values();
    }

    /**
     * Adds a customer order to the collection
     * @param order the order to add
     */
    public void addOrder(CustomerOrder order) {
        ordersMap.put(order.getOrderNumber(), order);
    }

    /**
     * A method called getOrder
     * it returns one customer order from the map using the order number
     * @param orderNumber the order number to search for
     */
    public CustomerOrder getOrder(int orderNumber) {
        return ordersMap.get(orderNumber);
    }

    /**
     * A method called printOrders
     * it prints all the orders
     */
    public void printOrders() {
        for (CustomerOrder order : ordersMap.values()) {
            System.out.println(order);
        }
    }
}
