import java.util.TreeMap;
import java.util.Collection;
/**
 * A class called AllCustomers containing a TreeMap of customer objects
 */
public class AllCustomers {
    private final TreeMap<Integer, Customer> customersMap = new TreeMap<>();

    /**
     * A method called addCustomer that adds a customer to the TreeMap
     *
     * @param customer the customer to add
     */
    public void addCustomer(Customer customer) {
        customersMap.put(customer.customerCode(), customer);
    }

    /**
     * Returns all Customer objects in the TreeMap.
     *
     * @return A collection of all customers.
     */
    public Collection<Customer> getCustomers() {
        return customersMap.values();
    }

    /**
     * A method called printCustomers that prints all the values in the Map
     *
     * @return the values in the Map
     */
    public void printCustomers() {
        for (Customer customer : customersMap.values()) {
            System.out.println(customer);
        }
    }
}
