import java.util.*;

/**
 * A collection of batches.
 */
public class AllBatches
{
    private final Map<Integer, Batch> batches = new TreeMap<>();

    /**
     * Add batch to the map using the partcode as the key.
     */
    public void addBatch(Batch batch){
        batches.put(batch.getPartCode(), batch);
    }

    /**
     * Returns a collection of batches from the map
     */
    public Collection<Batch> getBatches(){
        return batches.values();
    }

    /**
     * Prints batches in the map
     */
    public void printBatches(){
        for (Batch batch : batches.values()){
            System.out.println(batch);
        }
    }

    /**
     * Returns a batches.values() as a string
     */
    @Override
    public String toString(){
        return batches.values().toString();
    }

}

