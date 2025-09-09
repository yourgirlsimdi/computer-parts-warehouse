public record PickListItem(Location theLocation, Batch theBatch) {
    @Override
    public String toString() {
        return String.format("%s: %s", theLocation, theBatch);
    }
}
