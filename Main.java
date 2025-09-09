import java.sql.SQLException;
import java.sql.SQLTimeoutException;
import java.util.*;

/**
 * Main class for the A2 assignment.
 * The main method connects to the database and retrieves
 * objects that store all the data from the database.
 */
public class Main {
    // A random number generator.
    private final static Random rand = new Random();
    // Access to the database.
    private static DatabaseHandler databaseHandler = null;

    /**
     * Read tables from the database and support some operations on the data.
     *
     * @param args Not used.
     * @throws SQLException If there are problems accessing the database.
     */
    public static void main(String[] args) throws SQLException {
        setup();

        AllParts allParts = databaseHandler.readParts();
        Warehouse theWarehouse = databaseHandler.readWarehouse();
        //theWarehouse.printOccupiedLocations();
        AllCustomerOrders allCustomerOrders = databaseHandler.readCustomerOrders();
        allCustomerOrders.printOrders();

        //part5mainmethod thingy to add
        AllPurchaseOrders allPurchaseOrders = databaseHandler.readPurchaseOrders();
        allPurchaseOrders.printOrders();


        //allParts.printParts();

        part1(theWarehouse);
        part2(databaseHandler);
        part3(databaseHandler, allParts, allCustomerOrders);
        part4(theWarehouse, allCustomerOrders);
        part5(databaseHandler, theWarehouse, allParts, allPurchaseOrders);
        part6(theWarehouse, allCustomerOrders, allPurchaseOrders);
        part7(theWarehouse, allCustomerOrders);
        AllDeliveries allDeliveries = databaseHandler.readDeliveries();
        part8(databaseHandler, theWarehouse, allDeliveries);
    }

    /**
     * Test completion of part 1 of the assignment.
     */
    public static void part1(Warehouse theWarehouse) {
        System.out.println("Part 1 tests");
        // TODO: Complete this part.
        // Print the locations that contain at least one part.
        List<Location> partLocations = theWarehouse.getPartLocations();
        System.out.println("Part1a: Results of running getPartLocations: " +
                partLocations);

        // Print details of the part at a random location.
        System.out.print("Part1b: Results of running getBatchAt: ");
        if (!partLocations.isEmpty()) {
            Location theLocation = partLocations.get(
                    rand.nextInt(partLocations.size()));
            Batch aBatch = theWarehouse.getBatchAt(theLocation);
            System.out.printf("At location %s is %s%n", theLocation, aBatch);
        } else {
            System.out.println("No parts available.");
        }

        // Print the count of a random part that is in the warehouse.
       List<Integer> availableParts = theWarehouse.getAvailablePartCodes();
        //System.out.println("Results of running getAvailablePartCodes:");
        //System.out.println(availableParts);

        // Select a random part code.
        int index = rand.nextInt(availableParts.size());
        int partCode = availableParts.get(index);
        int count = theWarehouse.getPartCount(partCode);
        System.out.printf("Part1c: getPartCount: There are %d boxes of part %d%n",
                count, partCode);

        // Print the locations of a random part.
        index = rand.nextInt(availableParts.size());
        partCode = availableParts.get(index);
        List<Location> locationsOfPart = theWarehouse.findPart(partCode);
        System.out.printf("Part1d: findPart: Part %s is at location(s): %s%n",
                partCode, locationsOfPart);




        System.out.println("=== End of part 1");
        System.out.println();
    }

    /**
     * Get the contents of the partTypes table and print the pairs.
     * @throws SQLException If there is an error accessing the database.
     */
    private static void part2(DatabaseHandler databaseHandler)  throws SQLException {
        System.out.println("Part 2 tests");
        // TODO: Complete this part.
        //call the readPartTypes method from the database handler
        Map<String, String> partTypes = databaseHandler.readPartTypes();

        //print the part types
        System.out.println("Part2: Results of running readPartTypes:");
        for (Map.Entry<String, String> entry : partTypes.entrySet()) {
            System.out.printf("Part type: %s, Description: %s%n",
                    entry.getKey(), entry.getValue());
        }

        System.out.println("=== End of part 2");
        System.out.println();
    }

    /**
     * Calculate the cost of each customer order.
     */
    private static void part3(DatabaseHandler databaseHandler, AllParts allParts,
                              AllCustomerOrders allCustomerOrders) throws SQLException  {
        System.out.println("Part 3 tests");
        // TODO: Complete this part.
        // Read customer order items from the database
        AllOrderItems allOrderItems = databaseHandler.readOrderItems("customerOrderItems");

        //for each order item, create a batch object
        for (OrderItem orderItem : allOrderItems.getOrderItems()) {
            int orderNumber = orderItem.orderNumber();
            int partCode = orderItem.partCode();
            int quantity = orderItem.quantity();

            // Look up the CustomerOrder object using the order number
            CustomerOrder customerOrder = allCustomerOrders.getOrder(orderNumber);
            if (customerOrder != null) {
                // Create a Batch object from the part code and quantity
                Batch batch = new Batch(partCode, quantity);

                // Add the Batch object to the CustomerOrder
                customerOrder.addBatch(batch);
            } else {
                System.err.println("Order not found for order number: " + orderNumber);
            }
        }

        // Calculate the cost of each customer order and print the results
        for (CustomerOrder order : allCustomerOrders.getOrders()) {
            double cost = allParts.getCost(order);
            System.out.printf("Order %d costs £%.2f%n", order.getOrderNumber(), cost);
        }
        //add order items to
        //call to print customers
        AllCustomers allCustomers = databaseHandler.readCustomers();
        //System.out.println("=== All Customers");
        //allCustomers.printCustomers();


        System.out.println("=== End of part 3");
        System.out.println();
    }

    /**
     * Check which unfilled orders can be filled.
     */
    public static void part4(Warehouse theWarehouse, AllCustomerOrders allCustomerOrders) {
        System.out.println("Part 4 tests");
        // TODO: Complete this part.

        //iterate over the customer oders
        for (CustomerOrder order : allCustomerOrders.getOrders()) {
            boolean canFulfill = true;

            //check if each batch can be filled
            for (Batch batch : order.getAllBatches().getBatches()) {
                int availableStock = theWarehouse.getPartCount(batch.getPartCode());

                if (availableStock < batch.getQuantity()) {
                    canFulfill = false;
                    break;
                }
            }

            if (canFulfill) {
                System.out.printf("Customer order %d: is in stock.%n", order.getOrderNumber());
            } else {
                System.out.printf("Customer order %d: needs a purchase order.%n", order.getOrderNumber());
            }
        }
        System.out.println("=== End of part 4");
        System.out.println();
    }

    /**
     * Create a purchase order for any parts not currently in stock.
     * @param databaseHandler The database handler.
     */
    private static void part5(DatabaseHandler databaseHandler, Warehouse theWarehouse,
                              AllParts allParts, AllPurchaseOrders allPurchaseOrders)
            throws SQLException {
        System.out.println("Part 5 tests");
        // TODO: Complete this part.
        //call the readOrderItems method from the database handler
        AllOrderItems allOrderItems = databaseHandler.readOrderItems("purchaseOrderItems");

        //for each order item, create a batch object from the partcode and quantity
        for (OrderItem item : allOrderItems.getOrderItems()) {
            //create a batch from the part code and quantity
            Batch batch = new Batch(item.partCode(), item.quantity());

            //find the matching purchase order
            PurchaseOrder order = allPurchaseOrders.getOrder(item.orderNumber());
            if (order != null) {
                //add it to the PurchaseOrder
                order.addBatch(batch);
            }
        }

        //create stock for out of stock parts
        PurchaseOrder restockOrder = theWarehouse.createRestockOrder(allParts);
        if (restockOrder != null) {
            allPurchaseOrders.addOrder(restockOrder);
            System.out.println("=== Restock order ==");
            System.out.println(restockOrder);
        }

        //print all purchase orders
        System.out.println("=== All Purchase orders ==");
        allPurchaseOrders.printOrders();

        System.out.println("=== End of part 5");
        System.out.println();
    }

    /**
     * Generate a purchase order for an unfilled order that cannot be filled.
     * Only order parts from the customer order for which there are not
     * enough in the warehouse.
     */
    public static void part6(Warehouse theWarehouse, AllCustomerOrders allCustomerOrders,
                             AllPurchaseOrders allPurchaseOrders) {
        System.out.println("Part 6 tests");
        // TODO: Complete this part.
        //find customer orders that have not been fulfilled
        List<CustomerOrder> unfilledOrders = new ArrayList<>();
        for (CustomerOrder order : allCustomerOrders.getOrders()) {
            if (!order.isFulfilled() && !theWarehouse.canBeFilled(order)) {
                unfilledOrders.add(order);
            }
        }
            //create purchase orders for unfilled orders
        for (CustomerOrder order : unfilledOrders) {
            PurchaseOrder purchaseOrder = theWarehouse.createPurchaseOrder(order);
            if (purchaseOrder != null) {
                allPurchaseOrders.addOrder(purchaseOrder);
                String poString = String.format("Purchase order: %d ordered on %s for items: %s",
                        purchaseOrder.getPurchaseOrderNumber(),
                        purchaseOrder.getDateOrdered(),
                        purchaseOrder.getAllBatches());

                System.out.printf("Customer order %d triggered %s%n",
                        order.getOrderNumber(),
                        poString.replace("Batch", "Part code") // Fix wording
                                .replace("fulfilled", "")       // Remove status
                );
            }
        }

        System.out.println("=== End of part 6");
        System.out.println();
    }

    /**
     * Generate a pick list for at least one customer order that
     * can be fulfilled.
     */
    public static void part7(Warehouse theWarehouse, AllCustomerOrders allCustomerOrders) {
        System.out.println("Part 7 tests");
        // TODO: Complete this part.

        //Find an order that meets the criteria in the brief
        CustomerOrder order = allCustomerOrders.getOrders().stream()
                .filter(o -> !o.isFulfilled())
                .filter(theWarehouse::canBeFilled)
                .findFirst()
                .orElse(null);

        if (order != null) {
            List<PickListItem> pickList = theWarehouse.createAPickList(order);
            order.setFulfilled();

            System.out.println("Pick list for order " + order.getOrderNumber() + ":");
            pickList.forEach(item -> System.out.println("- " + item));
        }

        System.out.println("=== End of part 7");
        System.out.println();
    }

    /**
     * Store the contents of a random delivery in the warehouse.
     */
    public static void part8(DatabaseHandler databaseHandler, Warehouse theWarehouse,
                             AllDeliveries allDeliveries)
            throws SQLException {
        System.out.println("Part 8 tests");
        // TODO: Complete this part.
        //call the readOrderItems method from the database handler with the argument deliveryItems
        AllOrderItems allOrderItems = databaseHandler.readOrderItems("deliveryItems");
        //add each order item to the correct delivery ibject in the AllDeliveries object
        //AllDeliveries allDeliveries = new AllDeliveries();
        //print a sample of the deliveries to check that they look correct
        for (OrderItem item : allOrderItems.getOrderItems()) {
            Delivery delivery = allDeliveries.getDelivery(item.orderNumber());
            if (delivery != null) {
                delivery.addBatch(new Batch(item.partCode(), item.quantity()));
            }
        }

        //find unfilled orders that can be filled
        List<Delivery> unfulfilledDeliveries = new ArrayList<>();
        for (Delivery delivery : allDeliveries.getDeliveries()) {
            if (!delivery.isFulfilled()) {
                unfulfilledDeliveries.add(delivery);
            }
        }

        if (!unfulfilledDeliveries.isEmpty()) {
            //pick a random delivery
            Delivery randomDelivery = unfulfilledDeliveries.get(
                    rand.nextInt(unfulfilledDeliveries.size()));

            System.out.println("Random delivery: " + randomDelivery);

            //store the contents of the delivery in the warehouse
            List<Location> usedLocation = theWarehouse.storeDelivery(randomDelivery);
            randomDelivery.setFulfilled();

            //print storage results
            System.out.println("Items stored at locations: ");
            for (Location location : usedLocation) {
                Batch batch = theWarehouse.getBatchAt(location);
                System.out.printf("- %s: %d boxes of part %d%n",
                        location, batch.getQuantity(), batch.getPartCode());
            }
        }

        System.out.println("=== End of part 8");
        System.out.println();
    }

    /**
     * Set up the connection to the database.
     * If the connection fails, the program will exit.
     */
    private static void setup() {
        try {
            databaseHandler = new DatabaseHandler();
        } catch (SQLTimeoutException e) {
            System.err.println("Failed to connect to the database.");
            System.exit(1);
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Failed to access the database: " + e);
            System.exit(1);
        }
    }

}
