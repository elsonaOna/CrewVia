package crewvia.model;


public class FlightAttendant extends CabinCrew {

    private final String qualifications;
    private int flightsCompleted;

    public FlightAttendant(String name,
                           String safetyCertification,
                           String qualifications,
                           boolean firstAidCertified,
                           java.util.List<String> languages,
                           int flightsCompleted,
                           double salary,
                           int yearsOfExperience,
                           String email,
                           String phoneNumber) {

        super(name, safetyCertification,
                firstAidCertified, languages,
                salary, yearsOfExperience, email, phoneNumber);

        requireText(qualifications, "Qualifications");
        if (flightsCompleted < 0) {
            throw new IllegalArgumentException("Flights completed cannot be negative.");
        }

        this.qualifications = qualifications.trim();
        this.flightsCompleted = flightsCompleted;
    }

    public String getQualifications() {
        return qualifications;
    }

    public int getFlightsCompleted() {
        return flightsCompleted;
    }

    public void setFlightsCompleted(int flightsCompleted) {
        if (flightsCompleted < 0) {
            throw new IllegalArgumentException("Flights completed cannot be negative.");
        }
        this.flightsCompleted = flightsCompleted;
    }

    @Override
    public String displayRoleDetails() {
        return super.displayRoleDetails()
                + " | Role: Flight Attendant"
                + " | Qualifications: " + qualifications
                + " | Flights completed: " + flightsCompleted;
    }

    public String servePassengers() {
        if (!isAvailableForDuty()) {
            return "Flight attendant " + getName()
                    + " cannot serve passengers: "
                    + getStatus().getDescription() + ".";
        }
        return "Flight attendant " + getName()
                + " is serving meals and drinks to passengers.";
    }

    public String assistPassengers() {
        if (!isAvailableForDuty()) {
            return "Flight attendant " + getName()
                    + " cannot assist passengers: "
                    + getStatus().getDescription() + ".";
        }
        return "Flight attendant " + getName()
                + " is helping passengers with their requests.";
    }
}