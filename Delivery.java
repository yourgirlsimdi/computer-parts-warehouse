import java.util.Objects;

public class Delivery implements Comparable<Delivery> {
    private final int deliveryNumber;
    private final Date dateDelivered;
    private boolean fulfilled;
    private final AllBatches allBatches;


    /**
     * Delivery from the deliveries table in the database.
     * @param deliveryNumber The unique delivery number.
     * @param dateDelivered The date the delivery was made.
     */
    public Delivery(int deliveryNumber, Date dateDelivered, boolean fulfilled) {
        this.deliveryNumber = deliveryNumber;
        this.dateDelivered = dateDelivered;
        this.fulfilled = false;
        this.allBatches = new AllBatches();
    }

    /**
     * A method called getDeliveryNumber that returns the delivery number.
     * @return The delivery number.
     */
    public int getDeliveryNumber() {
        return deliveryNumber;
    }

    /**
     * A method called getDateDelivered that returns the date the delivery was made.
     * @return The date the delivery was made.
     */
    public Date getDateDelivered() {
        return dateDelivered;
    }

    /**
     * A method called isFulfilled that returns whether the delivery has been fulfilled.
     * @return Whether the delivery has been fulfilled.
     */
    public boolean isFulfilled() {
        return fulfilled;
    }

    /**
     * A method that sets the order to true
     * it takes no parameters and returns nothing.
     */
    public void setFulfilled() {
        this.fulfilled = true;
    }

    /**
     * A method that returns all batches
     */
    public AllBatches getAllBatches() {
        return allBatches;
    }

    /**
     * A method that adds a batch to the order
     * @param batch The batch to add
     */
    public void addBatch(Batch batch) {
        allBatches.addBatch(batch);
    }

    /**
     *
     * An overriden toString method that returns a string of the delivery
     * @return A string of the delivery
     */
    @Override
    public String toString() {
        return "Delivery: " + deliveryNumber + (fulfilled ? " fulfilled" : " not fulfilled") + ", delivered on " +
                dateDelivered + " for batches: " + allBatches;
    }

    /**
     * A method that compares two deliveries by their delivery number.
     * @param other The delivery to compare to.
     */
    @Override
    public int compareTo(Delivery other) {
        return Integer.compare(deliveryNumber, other.deliveryNumber);
    }

    /**
     * An equals method that checks if a delivery is equal to anothr object
     * @param obj The object to compare to.
     * @return Whether the delivery is equal to the object.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Delivery)) {
            return false;
        }
        Delivery other = (Delivery) obj;
        return deliveryNumber == other.deliveryNumber;
    }

    /**
     * An overriden hashcode method  that returns a hashcode of the delivery
     * @return A hashcode of the delivery based on the delivery number.
     */
    @Override
    public int hashCode() {
        return Objects.hash(deliveryNumber);
    }


}
