import java.util.Objects;
/**
 * Repreents a customer from the custmer table
 * @param customerCode
 * @param businessName
 * @param vatNumber
 * @param email
 * @param phoneNumber
 * @param address
 */
public record Customer(int customerCode, String businessName, String vatNumber, String email, String phoneNumber, String address) implements Comparable<Customer> {
    @Override
    public String toString() {
        return businessName + ", " + address;
    }

    /**
     * Compares two customers based on their customer code
     */
    @Override
    public int compareTo(Customer other) {
        return Integer.compare(customerCode, other.customerCode);
    }

    /**
     * Overrides the equals method to compare two customers based on their customer code
     * @param obj the object to compare to
     * @return true if the customer codes are equal, false if otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Customer)) {
            return false;
        }

        Customer otherCustomer = (Customer) obj;
        return customerCode == otherCustomer.customerCode;
    }

    /**
     * Overrides the hashCode method to return the hash code of the customer code
     * @return the hash code of the customer code
     */
    @Override
    public int hashCode() {
        return Objects.hash(customerCode);
    }
}
