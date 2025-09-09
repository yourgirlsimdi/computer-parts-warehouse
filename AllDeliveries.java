import java.util.List;
import java.util.TreeMap;
import java.util.Collection;
import java.util.ArrayList;

public class AllDeliveries {
    private final TreeMap<Integer, Delivery> deliveriesMap = new TreeMap<>();

    /**
     * A method called addDelivery
     * it adds a Delivery to the collection
     * @param delivery the delivery to add
     */
    public void addDelivery(Delivery delivery) {
        deliveriesMap.put(delivery.getDeliveryNumber(), delivery);
    }

    /**
     * A method called getDelivery
     * it returns a Delivery for a given delivery number
     * @param deliveryNumber the delivery number
     * @return the Delivery
     */
    public Delivery getDelivery(int deliveryNumber) {
        return deliveriesMap.get(deliveryNumber);
    }

    /**
     * A method that gets all the deliveries
     * @return all the deliveries in the collection
     */
    public Collection<Delivery> getDeliveries() {
        return deliveriesMap.values();
    }

    /**
     * A method called printDeliveries
     * it prints all the values in the map
     */
    public void printDeliveries() {
        for (Delivery delivery : deliveriesMap.values()) {
            System.out.println(delivery);
        }
    }

    /**
     * A method that gets a list of delivery numbers FOR UNFULFILLED DELIVERIES
     * @return all the delivery numbers in the collection
     */
    public List<Integer> getUnfulfilledDeliveryNumbers() {
        List<Integer> unfulfilled = new ArrayList<>();
        for (Delivery delivery : deliveriesMap.values()) {
            if (!delivery.isFulfilled()) {
                unfulfilled.add(delivery.getDeliveryNumber());
            }
        }
        return unfulfilled;
    }
}
