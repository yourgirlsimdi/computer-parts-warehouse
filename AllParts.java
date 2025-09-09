import java.util.Collection;
import java.util.TreeMap;

/**
 * Defines a public class called AllParts
 * This class manages the collection of Part objects using a TreeMap
 * TreeMap field is named partMap
 * @author Jensine Chisimdi Eso
 */



public class AllParts {
    private final TreeMap<Integer, Part> partMap;

    /**
     * A constructor that initializes the partMap
     */
    public AllParts() {
        partMap = new TreeMap<>();
    }

    /**
     * A methos that returns all the values in the Map
     */
    public Collection<Part> getParts(){
        return partMap.values();
    }

    /**
     * A method that adds a part to the partMap
     * @param part the part to be added
     * @throws IllegalArgumentException if parts already exists
     */
    public void addPart(Part part){

        if (partMap.containsKey(part.partCode())) {
            throw new IllegalArgumentException("Part with code" + part.partCode() + " already exists");
        }
        //add the part to the partMap if it doesn't already exist
        partMap.put(part.partCode(), part);
    }

    /**
     * A method that prints all values in the Map
     */
    public void printParts(){
        for (Part part : partMap.values()){
            System.out.println(part);
        }
    }

    /**
     * A method called getCost
     * This method calculates the total cost of each customer order
     * @param order the order to be processed
     * @return the total cost of the order
     */
    public double getCost(CustomerOrder order) {
        double totalCost = 0;

        //get the batches from the customers order
        for (Batch batch : order.getAllBatches().getBatches()) {
            Part part = partMap.get(batch.getPartCode());
            if (part == null) {
                throw new IllegalArgumentException("Part with code " + batch.getPartCode() + " does not exist");
            }
            //calculate the cost of the batch
            totalCost += part.price() * batch.getQuantity();
        }
        return totalCost;

    }

}
