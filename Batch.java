/**
 * A part and how many of them.
 */
public class Batch implements Comparable<Batch>
{
    // The part code.
    private final int partCode;
    // The number of this part.
    private int quantity;

    /**
     * A part and a number of items.
     * @param partCode The part code.
     * @param quantity The number of items of this part code.
     */
    public Batch(int partCode, int quantity)
    {
        this.partCode = partCode;
        this.quantity = quantity;
    }

    /**
     * A method that increases the quantity of a batch
     * @param incAmount The amount to increase the quantity by.
     */
    public void increaseQuantity(int incAmount){
        quantity += incAmount;
    }

    /**
     * A method that reduces the quantity of a batch
     * @param redAmount the object to be compared.
     */
    public void reduceQuantity(int redAmount){
        quantity -= redAmount;
    }

    /**
     * A method that returns the part code of a batch
     */
    public int getPartCode()
    {
        return partCode;
    }

    /**
     * A method that returns the quantity of a batch
     */
    public int getQuantity()
    {
        return quantity;
    }

    /**
     * An overriden toString method
     */
    @Override
    public String toString()
    {
        return "Part code: " + partCode + ", quantity " + quantity;
    }


    @Override
    public int compareTo(Batch other)
    {
        return partCode - other.partCode;
    }
}
