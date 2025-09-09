/**
 * Location record that represents a single location in the warehouse
 * It has a row and column
 * @author Jensine
 * @param row
 * @param column
 */

public record Location(int row, int column) {
    @Override
    public String toString() {
        return String.format("(%d,%d)", row, column);
    }
}
