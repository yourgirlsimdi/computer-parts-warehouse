import java.util.Objects;

public class CustomerOrder implements Comparable<CustomerOrder> {
    private final int orderNumber;
    private final int customerCode;
    private final Date dateOrdered;
    private boolean fulfilled;
    private final AllBatches allBatches;

    /**
     * Customer order from the customerOrders table in the database.
     * @param orderNumber The unique order number.
     * @param customerCode The unique customer code.
     * @param dateOrdered The date the order was placed.
     */
    public CustomerOrder(int orderNumber, int customerCode, Date dateOrdered, boolean fulfilled) {
        this.orderNumber = orderNumber;
        this.customerCode = customerCode;
        this.dateOrdered = dateOrdered;
        this.fulfilled = false;
        this.allBatches = new AllBatches();
    }

    /**
     * A method called getOrderNumber that returns the customer order.
     *
     * @return The customer order.
     */
    public int getOrderNumber() {
        return orderNumber;
    }

    /**
     * A method called getCustomerCode that returns the customer code.
     *
     * @return The customer code.
     */
    public int getCustomerCode() {
        return customerCode;
    }

    /**
     * A method called getDateOrdered that returns the date the order was placed.
     *
     * @return The date the order was placed.
     */
    public Date getDateOrdered() {
        return dateOrdered;
    }

    /**
     * A method called isFulfilled that returns whether the order has been fulfilled.
     *
     * @return Whether the order has been fulfilled.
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
     * An overridden toString method that returns a particular string
     * @return The string
     */
    @Override
    public String toString() {
        String fulfilled = this.fulfilled ? ", fulfilled" : ", not fulfilled";
        return "For customer " + customerCode + ", order " + orderNumber + fulfilled + ", ordered on " + dateOrdered + " for batches " + allBatches;
    }

    /**
     * A method that compares the customer otder to another object
     * @param other The object to compare
     */
    @Override
    public int compareTo(CustomerOrder other) {
        return Integer.compare(this.orderNumber, other.orderNumber);
    }

    /**
     * Overrides the equals method where order number must be the same for equality
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomerOrder)) {
            return false;
        }

        CustomerOrder otherCustomerOrder = (CustomerOrder) obj;
        return orderNumber == otherCustomerOrder.orderNumber;
    }

    /**
     * Overrides the hashCode method to return the hash code of the order number
     */
    @Override
    public int hashCode() {
        return Objects.hash(orderNumber);
    }

}
