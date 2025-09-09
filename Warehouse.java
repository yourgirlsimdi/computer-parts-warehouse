import java.util.*;

/**
 * The warehouse.
 * It is divided into a rectangular grid for storing batches.
 * Each batch consists of a part number and a quantity
 * Only one type of part is stored in any location of the grid.
 */
public class Warehouse {
    // The maximum quantity in any location of the grid.
    private static final int MAX_AMOUNT = 500;
    // The number of rows and columns.
    private final int numRows, numCols;
    // The grid.
    // Empty locations must be stored as null values.
    private final Batch[][] grid;

    /**
     * Create an empty warehouse of the given number of rows and columns.
     * @param numRows The number of rows.
     * @param numCols The number of columns.
     */
    public Warehouse(int numRows, int numCols){
        this.numRows = numRows;
        this.numCols = numCols;
        grid = new Batch[this.numRows][this.numCols];
    }

    /**
     * A method that adds to the contents of the warehouse
     * it takes a location object and batch object as its parameter
     * it gets the row and column of the location to index the grid array
     *
     */
    public void addToWarehouse(Location location, Batch batch){
        int row = location.row();
        int col = location.column();
        grid[row][col] = batch;

        if (row>=0 && row<20 && col>=0 && col<30){
            grid[row][col] = batch;
        } else {
            throw new IllegalArgumentException("Invalid location");

        }
    }

    /**
     * A method called printOccupiedLocations
     * that prints the row, column and batch details of all the locations in the grid array
     * that contain batches. Those will be locations that are not null
     */
    public void printOccupiedLocations(){
        for (int row = 0; row < numRows; row++){
            for (int col = 0; col < numCols; col++){
                if (grid[row][col]!=null) {
                    Batch batch = grid[row][col];
                    System.out.printf("%d,%d, Part code: %d, quantity %d%n", row, col, batch.getPartCode(), batch.getQuantity());

                }
            }
        }
    }

    /**
     * A method called gatPartLOcations that iretates over the grid
     * It creates a location object containing the row and column value of that location only if the location is not null
     * It then adds the location object to the list
     * @return list of locations
     */
    public List<Location> getPartLocations(){
        List<Location> partLocations = new ArrayList<>();
        for (int row = 0; row<numRows; row++){
            for (int col = 0; col<numCols; col++){
                if (grid[row][col]!=null){
                    partLocations.add(new Location(row, col));
                }
            }
        }
        return partLocations;
    }

    /**
     * A method called getBatchAt that takes a location parameter and returns a batch object
     * @param location the location of the batch
     * @return, the batch at the location
     */
    public Batch getBatchAt(Location location){
        int row = location.row();
        int col = location.column();
        return grid[row][col];
    }

    /**
     * A method called getAvailablePartCodes
     * It takes no parameters
     * @return list of part codes
     */
    public List<Integer> getAvailablePartCodes(){
        List<Integer> partCodes = new ArrayList<>();
        for (int row = 0; row<numRows; row++){
            for (int col = 0; col<numCols; col++){
                if (grid[row][col]!=null){
                    partCodes.add(grid[row][col].getPartCode());
                }
            }
        }
        return new ArrayList<>(partCodes);
    }

    /**
     * A method called getPartCount
     * @param partCode the part code
     * @return the total quantity of the part in the warehouse
     */
    public int getPartCount(int partCode){
        int totalQuantity = 0;
        for (int row = 0; row<numRows; row++){
            for (int col = 0; col<numCols; col++){
                if (grid[row][col]!=null && grid[row][col].getPartCode()==partCode){
                    totalQuantity += grid[row][col].getQuantity();
                }
            }
        }
        return totalQuantity;
    }

    /**
     * A method called findPart
     * @param partCode the part code
     * @return the location of the part
     */
    public List<Location> findPart(int partCode){
        List<Location> locations = new ArrayList<>();
        for (int row = 0; row<numRows; row++){
            for (int col = 0; col<numCols; col++){
                if (grid[row][col]!=null && grid[row][col].getPartCode()==partCode){
                    locations.add(new Location(row, col));
                }
            }
        }
        return locations;
    }

    /**
     * A method called canBeFilled
     * It checks each batch in the customers order against the number of that part in the warehouse
     * @param order the order
     * @return true if the order can be filled
     */
    public boolean canBeFilled(CustomerOrder order){
        for (Batch batch : order.getAllBatches().getBatches()) {
            int partCode = batch.getPartCode();
            int requiredQuantity = batch.getQuantity();
            int availableQuantity = getPartCount(partCode);

            if (availableQuantity < requiredQuantity) {
                return false;
            }
        }
        return true;
    }

    /**
     * A method called createRestockOrder
     * It takes the ALlParts object as its parameter
     * @param allParts the parts
     * @return the PurchaseOrder
     */
    public PurchaseOrder createRestockOrder(AllParts allParts){
        PurchaseOrder restockOrder = null;
        //check every part in the system
        for (Part part : allParts.getParts()){
            int partCode = part.partCode();
            int quantity = getPartCount(partCode);

            //if a part is out of stock it performs the following code
            if (quantity == 0){
                //create purchase order if it does not exist
                if (restockOrder == null){
                    restockOrder = new PurchaseOrder();
                }
                //Add part to the restock order with a quantity of 50
                restockOrder.addBatch(new Batch(partCode, 50));
            }
        }
        return restockOrder;
    }

    /**
     * A method called createPurchaseOrder
     * It takes the customer order as its parameter
     * @param order the order
     * @return the PurchaseOrder
     */
    public PurchaseOrder createPurchaseOrder(CustomerOrder order) {
        PurchaseOrder purchaseOrder = null;

        for (Batch batch : order.getAllBatches().getBatches()) {
            int partCode = batch.getPartCode();
            int requiredQuantity = batch.getQuantity();
            int availableQuantity = getPartCount(partCode);

            if (availableQuantity < requiredQuantity) {
                //ensures purchase order is created when an item is out of stock
                if (purchaseOrder == null) {
                    purchaseOrder = new PurchaseOrder();
                }
                purchaseOrder.addBatch(new Batch(partCode, requiredQuantity - availableQuantity));
            }
        }
        return purchaseOrder;
    }

    /**
     * A method called createAPickList
     * It takes the customer order as its parameter
     * @param order the order
     * @return a list of PickListItem
     */
    public List<PickListItem> createAPickList(CustomerOrder order) {
        List<PickListItem> pickList = new ArrayList<>();

        for (Batch orderBatch : order.getAllBatches().getBatches()) {
            int needed = orderBatch.getQuantity();
            int partCode = orderBatch.getPartCode();

            //find all locations with this part
            List<Location> partLocations = findPart(partCode);

            for (Location location : partLocations) {
                if (needed <= 0) break;

                Batch warehouseBatch = getBatchAt(location);
                int available = warehouseBatch.getQuantity();
                int take = Math.min(needed, available);

                // Add to pick list
                pickList.add(new PickListItem(location, new Batch(partCode, take)));
                needed -= take;

                // Update warehouse stock
                warehouseBatch.reduceQuantity(take);
                if (warehouseBatch.getQuantity() == 0) {
                    grid[location.row()][location.column()] = null;
                }
            }
        }
        return pickList;
    }

    /**
     * A storeDelivery method that takes a Delivery object as a parameter
     * @return a list of locations
     */
    public List<Location> storeDelivery(Delivery delivery) {
        if (delivery == null) {
            throw new IllegalArgumentException("Delivery cannot be null");
        }

        List<Location> locations = new ArrayList<>();

        //find which locations already have the part in the batch
        for (Batch batch : delivery.getAllBatches().getBatches()) {
            int partCode = batch.getPartCode();
            int leftOver = batch.getQuantity();

            //add to existing locations with the same part
            List<Location> existingLocations = findPart(partCode);
            for (Location location : existingLocations) {
                if (leftOver <= 0) break;
                Batch warehouseBatch = getBatchAt(location);
                int space = MAX_AMOUNT - warehouseBatch.getQuantity();
                int addAmount = Math.min(leftOver, space);

                //Update warehouse stock
                if (addAmount > 0) {
                    warehouseBatch.increaseQuantity(addAmount);
                    leftOver -= addAmount;
                    locations.add(location);
                }
            }

            //use the empty locations to store items if there is any left
            if (leftOver > 0) {

                for (int row = 0; row < numRows; row++) {
                    for (int col = 0; col < numCols; col++) {

                        if (leftOver <= 0) break;

                        if (grid[row][col] == null) {
                            int addAmount = Math.min(leftOver, MAX_AMOUNT);
                            grid[row][col] = new Batch(partCode, addAmount);
                            leftOver -= addAmount;
                            locations.add(new Location(row, col));
                        }
                    }
                    if (leftOver == 0) break;
                }
            }
        }
        return locations;
    }
}
