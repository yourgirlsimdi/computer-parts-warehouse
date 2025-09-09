/**
 * A record that holds the details of a part in an inventory
 * It has a part code, type, manufacturer, description and price
 * @author Jensine
 */

public record Part(int partCode, String type, String manufacturer, String description, double price) {
    @Override
    public String toString() {
        return String.format("%d:, %s, %s, %s costs £%.2f", partCode, type, manufacturer, description, price);
    }
}