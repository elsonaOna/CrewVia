public enum Department {

    FLIGHT_OPERATIONS("Flight Operations");

    private final String displayName;

    Department(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}