/**
 * Shared data and behaviour for every airline employee.
 */
public abstract class Employee {

    private String id;
    private final String name;
    private final Department department;
    private EmploymentStatus status;

    private double salary;
    private int yearsOfExperience;
    private String email;
    private String phoneNumber;

    protected Employee(String name, Department department,
                       double salary, int yearsOfExperience,
                       String email, String phoneNumber) {

        requireText(name, "Employee name");
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null.");
        }
        if (salary < 0 || !Double.isFinite(salary)) {
            throw new IllegalArgumentException("Salary cannot be negative or invalid.");
        }
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience cannot be negative.");
        }
        requireText(email, "Email");
        if (!email.trim().matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new IllegalArgumentException("Email must be a valid email address.");
        }
        requireText(phoneNumber, "Phone number");

        this.name = name.trim();
        this.department = department;
        this.salary = salary;
        this.yearsOfExperience = yearsOfExperience;
        this.email = email.trim();
        this.phoneNumber = phoneNumber.trim();
        this.status = EmploymentStatus.ACTIVE;
    }

    public String getId() {
        if (id == null) {
            throw new IllegalStateException("Employee has not been added to a staff manager.");
        }
        return id;
    }

    public final void assignId(String id) {
        if (this.id != null) {
            throw new IllegalStateException("Employee ID has already been assigned.");
        }
        requireText(id, "Employee ID");
        this.id = id.trim();
    }

    protected static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank() || value.trim().equalsIgnoreCase("null")) {
            throw new IllegalArgumentException(fieldName + " cannot be empty or null.");
        }
        return value.trim();
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    public EmploymentStatus getStatus() {
        return status;
    }

    public double getSalary() {
        return salary;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setStatus(EmploymentStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Employment status cannot be null.");
        }
        this.status = status;
    }

    public void setSalary(double salary) {
        if (salary < 0 || !Double.isFinite(salary)) {
            throw new IllegalArgumentException("Salary cannot be negative or invalid.");
        }
        this.salary = salary;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience cannot be negative.");
        }
        this.yearsOfExperience = yearsOfExperience;
    }

    public void setEmail(String email) {
        String validEmail = requireText(email, "Email");
        if (!validEmail.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new IllegalArgumentException("Email must be a valid email address.");
        }
        this.email = validEmail;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = requireText(phoneNumber, "Phone number");
    }

    public String displayRoleDetails() {
        return "ID: " + id
                + " | Name: " + name
                + " | Department: " + department.getDisplayName()
                + " | Status: " + status.getDescription()
                + " | Salary: " + salary
                + " | Years of experience: " + yearsOfExperience
                + " | Email: " + email
                + " | Phone: " + phoneNumber;
    }

}