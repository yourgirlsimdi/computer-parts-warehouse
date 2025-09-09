import java.util.Collection;
import java.util.TreeMap;

public class AllPurchaseOrders {
    private final TreeMap<Integer, PurchaseOrder> ordersMap = new TreeMap<>();

    /**
     * A method called addOrder
     * it adds a PurchaseOrder to the collection
     * @param order the order to add
     */
    public void addOrder(PurchaseOrder order) {
        ordersMap.put(order.getPurchaseOrderNumber(), order);
    }

    /**
     * A getOrder method that returns a PurchaseOrder for a given order number
     * @param orderNumber the order number
     * @return the PurchaseOrder
     */
    public PurchaseOrder getOrder(int orderNumber) {
        return ordersMap.get(orderNumber);
    }


    /**
     * A method called printOrders
     * It prints all the values in the map
     * @return all the orders in the collection
     */
    public void printOrders() {
        Collection<PurchaseOrder> orders = ordersMap.values();
        for (PurchaseOrder order : orders) {
            System.out.println(order);
        }
    }

}
