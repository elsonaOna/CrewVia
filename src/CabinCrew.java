package crewvia.model;

import crewvia.enums.Department;
import crewvia.enums.EmploymentStatus;
import java.util.ArrayList;
import java.util.List;

public abstract class CabinCrew extends Employee {

    private final String safetyCertification;
    private final boolean firstAidCertified;
    private final List<String> languages;

    public CabinCrew(String name,
                     String safetyCertification,
                     boolean firstAidCertified,
                     List<String> languages,
                     double salary,
                     int yearsOfExperience,
                     String email,
                     String phoneNumber) {

        super(name, Department.CABIN_SERVICES,
                salary, yearsOfExperience, email, phoneNumber);

        if (safetyCertification == null
                || safetyCertification.trim().isEmpty()
                || safetyCertification.trim().equalsIgnoreCase("null")) {
            throw new IllegalArgumentException("Safety certification cannot be empty or null.");
        }
        if (languages == null || languages.isEmpty()) {
            throw new IllegalArgumentException("At least one language is required.");
        }

        for (String language : languages) {
            if (language == null
                    || language.trim().isEmpty()
                    || language.trim().equalsIgnoreCase("null")) {
                throw new IllegalArgumentException("Language cannot be empty or null.");
            }
        }

        this.safetyCertification = safetyCertification.trim();
        this.firstAidCertified = firstAidCertified;
        this.languages = new ArrayList<>();

        for (String language : languages) {
            this.languages.add(language.trim());
        }
    }

    public String getSafetyCertification() {
        return safetyCertification;
    }

    public boolean isFirstAidCertified() {
        return firstAidCertified;
    }

    public List<String> getLanguages() {
        return new ArrayList<>(languages);
    }

    protected boolean isAvailableForDuty() {
        return getStatus() == EmploymentStatus.ACTIVE;
    }

    @Override
    public String displayRoleDetails() {
        return super.displayRoleDetails()
                + " | Safety certification: " + safetyCertification
                + " | First aid certified: " + firstAidCertified
                + " | Languages: " + languages;
    }
}