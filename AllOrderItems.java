import java.util.List;
import java.util.ArrayList;

/**
 * A class called AllOrderItems
 * It stores a list of OrderItems
 */
public class AllOrderItems {
    private final List<OrderItem> orderItems = new ArrayList<>();

    /**
     * A method to add an OrderItem to the list
     * @param orderItem
     */
    public void addOrderItem(OrderItem orderItem) {
        orderItems.add(orderItem);
    }

    /**
     * A method to return the list of OrderItems
     * @return orderItems
     */
    public List<OrderItem> getOrderItems() {
        return orderItems;
    }
}
