public enum EmploymentStatus {

    ACTIVE("Active and available for duty"),
    ON_LEAVE("On approved leave"),
    SUSPENDED("Suspended from duty"),
    INACTIVE("No longer working for the airline");

    private final String description;

    EmploymentStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}