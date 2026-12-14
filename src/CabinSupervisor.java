import java.util.List;

public class CabinSupervisor extends CabinCrew {
    private final String supervisoryQualification;
    private int yearsOfExperience;
    private int teamSize;

    public CabinSupervisor(String name,
                           String safetyCertification,
                           String supervisoryQualification,
                           int yearsOfExperience,
                           boolean firstAidCertified,
                           List<String> languages,
                           int teamSize,
                           double salary,
                           int employeeYearsOfExperience,
                           String email,
                           String phoneNumber) {

        super(name, safetyCertification,
                firstAidCertified, languages,
                salary, employeeYearsOfExperience, email, phoneNumber);

        requireText(supervisoryQualification, "Supervisory qualification");
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience cannot be negative.");
        }
        if (teamSize < 0) {
            throw new IllegalArgumentException("Team size cannot be negative.");
        }
        this.supervisoryQualification = supervisoryQualification.trim();
        this.yearsOfExperience = yearsOfExperience;
        this.teamSize = teamSize;
    }

    public String getSupervisoryQualification() {
        return supervisoryQualification;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience cannot be negative.");
        }
        this.yearsOfExperience = yearsOfExperience;
    }

    public void setTeamSize(int teamSize) {
        if (teamSize < 0) {
            throw new IllegalArgumentException("Team size cannot be negative.");
        }
        this.teamSize = teamSize;
    }

    @Override
    public String displayRoleDetails() {
        return super.displayRoleDetails()
                + " | Role: Cabin Supervisor"
                + " | Supervisory qualification: " + supervisoryQualification
                + " | Experience: " + yearsOfExperience + " years"
                + " | Team size: " + teamSize;
    }

    public String conductBriefing() {
        if (!isAvailableForDuty()) {
            return "Supervisor " + getName()
                    + " cannot conduct a briefing: "
                    + getStatus().getDescription() + ".";
        }
        return "Supervisor " + getName()
                + " is briefing the cabin crew before departure.";
    }

    public String assignCrewTasks() {
        if (!isAvailableForDuty()) {
            return "Supervisor " + getName()
                    + " cannot assign tasks: "
                    + getStatus().getDescription() + ".";
        }
        return "Supervisor " + getName()
                + " is assigning duties to the cabin crew.";
    }
}
