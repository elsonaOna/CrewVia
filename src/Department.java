package crewvia.enums;


public enum Department {

    FLIGHT_OPERATIONS("Flight Operations"),
    CABIN_SERVICES("Cabin Services");

    private final String displayName;

    Department(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}