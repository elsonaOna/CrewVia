
public class Pilot extends Employee {

    private final String licenseNumber;
    private final String licenseType;
    private final String aircraftType;
    private double flightHours;

    public Pilot(String name, String licenseNumber,
                 double flightHours, String licenseType,
                 String aircraftType, double salary,
                 int yearsOfExperience, String email,
                 String phoneNumber) {

        super(name, Department.FLIGHT_OPERATIONS,
                salary, yearsOfExperience, email, phoneNumber);

        requireText(licenseNumber, "Pilot license number");
        if (flightHours < 0 || !Double.isFinite(flightHours)) {
            throw new IllegalArgumentException("Flight hours cannot be negative or invalid.");
        }
        requireText(licenseType, "License type");
        requireText(aircraftType, "Aircraft type");

        this.licenseNumber = licenseNumber.trim();
        this.flightHours = flightHours;
        this.licenseType = licenseType.trim();
        this.aircraftType = aircraftType.trim();
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public double getFlightHours() {
        return flightHours;
    }

    public String getLicenseType() {
        return licenseType;
    }

    public String getAircraftType() {
        return aircraftType;
    }

    public void addFlightHours(double hours) {
        if (hours <= 0 || !Double.isFinite(hours)) {
            throw new IllegalArgumentException("Hours to add must be greater than zero.");
        }
        double updatedHours = flightHours + hours;
        if (!Double.isFinite(updatedHours)) {
            throw new IllegalArgumentException("Flight hours cannot be invalid.");
        }
        flightHours = updatedHours;
    }

    private boolean canOperate() {
        return getStatus() == EmploymentStatus.ACTIVE;
    }

    @Override
    public String displayRoleDetails() {
        return super.displayRoleDetails()
                + " | Role: Pilot"
                + " | License: " + licenseNumber
                + " | License type: " + licenseType
                + " | Aircraft type: " + aircraftType
                + " | Flight hours: " + flightHours;
    }

    public String flyAircraft() {
        if (!canOperate()) {
            return "Pilot " + getName() + " cannot fly: "
                    + getStatus().getDescription() + ".";
        }
        return "Pilot " + getName() + " is operating the aircraft.";
    }

    public String performPreFlightCheck() {
        if (!canOperate()) {
            return "Pilot " + getName()
                    + " cannot run the pre-flight check: "
                    + getStatus().getDescription() + ".";
        }
        return "Pilot " + getName()
                + " completed the pre-flight check: the aircraft is ready for departure.";
    }
}