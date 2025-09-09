import java.util.Objects;

public class PurchaseOrder implements Comparable<PurchaseOrder> {

    private final int purchaseOrderNumber;
    private final Date dateOrdered; // Use the Date type defined in your project
    private boolean fulfilled;
    private final AllBatches allBatches;
    private static int nextOrderNumber = 0;


    /**
     * Purchase order from the purchaseOrders table in the database.
     * @param purchaseOrderNumber The order number.
     * @param dateOrdered The date the order was placed.
     * @param fulfilled Whether the order has been fulfilled.
     *
     */
    public PurchaseOrder(int purchaseOrderNumber, Date dateOrdered, boolean fulfilled) {
        this.purchaseOrderNumber = purchaseOrderNumber;
        this.dateOrdered = dateOrdered;
        this.fulfilled = fulfilled;
        this.allBatches = new AllBatches();
        if (purchaseOrderNumber >= nextOrderNumber) {
            nextOrderNumber = purchaseOrderNumber + 1;
        }
    }

    /**
     * A second consturctor that takes no parameters
     * it calls the previous constructor with the next order number, the current date and false for fulfilled.
     */
    public PurchaseOrder() {
        this(nextOrderNumber, Date.getNow(), false);
    }

    /**
     * A method called getPurchaseOrderNumber that returns the purchase order number.
     * @return The purchase order number.
     */
    public int getPurchaseOrderNumber() {
        return purchaseOrderNumber;
    }

    /**
     * A method called getDateOrdered that returns the date the order was placed.
     * @return The date the order was placed.
     */
    public Date getDateOrdered() {
        return dateOrdered;
    }

    /**
     * A method called isFulfilled that returns whether the order has been fulfilled.
     * @return Whether the order has been fulfilled.
     */
    public boolean isFulfilled() {
        return fulfilled;
    }

    /**
     * A method called setFulfilled that returns whether the order has been fulfilled.
     * @return sets it to true
     */
    public void setFulfilled() {
        this.fulfilled = true;
    }

    /**
     * A method called getAllBatches that returns all batches.
     * @return all batches
     */
    public AllBatches getAllBatches() {
        return allBatches;
    }

    /**
     * A method that adds a batch to allBatches
     * @param batch The batch to add.
     */
    public void addBatch(Batch batch) {
        allBatches.addBatch(batch);
    }

    /**
     * A static getter method called getNextOrderNumber
     * It returns the next order number.
     * @return The next order number.
     */
    public static int getNextOrderNumber() {
        return nextOrderNumber;
    }

    /**
     * An overriden toString method that returns a string representation of the purchase order.
     * @return A string representation of the purchase order.
     */
    @Override
    public String toString() {
        return "Purchase order: " + purchaseOrderNumber + (fulfilled ? " fulfilled" : " not fulfilled") + ", ordered on " +
                dateOrdered + " for batches: " + allBatches;
    }

    /**
     * A method that compares two purchase orders by their purchase order number.
     */
    @Override
    public int compareTo(PurchaseOrder other) {
        return Integer.compare(this.purchaseOrderNumber, other.purchaseOrderNumber);
    }

    /**
     * An overriden equals method that compares two purchase orders.
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseOrder)) {
            return false;
        }
        PurchaseOrder otherOrder = (PurchaseOrder) other;
        return this.purchaseOrderNumber == otherOrder.purchaseOrderNumber;
    }

    /**
     * An overriden hashCode method
     * Where the hashcode is created using the order number.
     * @return The hashcode.
     */
    @Override
    public int hashCode() {
        return Objects.hash(purchaseOrderNumber);
    }
}
