import java.util.List;
import java.util.Arrays;
import java.util.Scanner;
import crewvia.enums.Department;
import crewvia.manager.StaffManager;
import crewvia.model.Employee;
import crewvia.model.Pilot;
import crewvia.model.FlightAttendant;
import crewvia.model.CabinSupervisor;

/**
 * The console menu. This is the only class that reads input and prints;
 * all the rules live in the model classes.
 */
public class StaffConsole {

    private final StaffManager manager;
    private final Scanner scanner = new Scanner(System.in);
    private boolean inputEnded;

    public StaffConsole(StaffManager manager) {
        if (manager == null) {
            throw new IllegalArgumentException("Staff manager cannot be null.");
        }
        this.manager = manager;
    }

    public void run() {
        boolean running = true;

        while (running && !inputEnded) {
            printMenu();

            int choice = readInt("Choose an option: ");
            if (inputEnded) {
                break;
            }

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> displayAll();
                case 3 -> searchById();
                case 4 -> removeEmployee();
                case 5 -> displayByDepartment();
                case 6 -> System.out.println(
                        "Total employees: " + manager.getEmployeeCount()
                );
                case 7 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println(
                        "That option does not exist. Please choose 1 to 7."
                );
            }
        }

        if (inputEnded && running) {
            System.out.println("\nInput ended. Exiting.");
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== CrewVia - Airline Staff Management ===");
        System.out.println("1. Add an employee");
        System.out.println("2. Display all employees");
        System.out.println("3. Search for an employee by ID");
        System.out.println("4. Remove an employee");
        System.out.println("5. Display employees by department");
        System.out.println("6. Display total employees");
        System.out.println("7. Exit");
    }

    private void addEmployee() {

        System.out.println("\nEmployee type:");
        System.out.println("1. Pilot");
        System.out.println("2. Flight attendant");
        System.out.println("3. Cabin supervisor");

        int type = readInt("Choose type: ");

        if (inputEnded || type < 1 || type > 3) {
            if (!inputEnded) {
                System.out.println("That employee type does not exist.");
            }
            return;
        }

        System.out.println("\nChoose a value for each attribute.");
        System.out.println("Select a preset or choose the last option to enter your own.");

        String[] nameOptions;
        if (type == 1) {
            nameOptions = new String[]{"Demo Pilot", "Alex Morgan", "Sam Taylor"};
        } else if (type == 2) {
            nameOptions = new String[]{"Demo Flight Attendant", "Jamie Lee", "Sam Taylor"};
        } else {
            nameOptions = new String[]{"Demo Cabin Supervisor", "Jordan Blake", "Sam Taylor"};
        }

        String name = readTextChoice("Name", nameOptions);
        double salary = readDoubleChoice("Salary", new double[]{3500, 6000, 9000});
        int experience = readIntChoice("Years of experience", new int[]{0, 5, 10});
        String email = readTextChoice("Email",
                new String[]{"demo.employee@crewvia.com", "crew.member@crewvia.com"});
        String phoneNumber = readTextChoice("Phone number",
                new String[]{"+355690000001", "+355690000002"});

        Employee employee;

        // PILOT
        if (type == 1) {
            String licenseNumber = readTextChoice("Pilot license number",
                    new String[]{"DEMO-ATPL-01", "ATPL-2025"});
            double flightHours = readDoubleChoice("Flight hours", new double[]{500, 1200, 3000});
            String licenseType = readTextChoice("License type",
                    new String[]{"ATPL", "CPL", "PPL"});
            String aircraftType = readTextChoice("Aircraft type",
                    new String[]{"Boeing 737", "Airbus A320", "Boeing 787"});

            if (inputEnded) {
                return;
            }

            employee = new Pilot(
                    name,
                    licenseNumber,
                    flightHours,
                    licenseType,
                    aircraftType,
                    salary,
                    experience,
                    email,
                    phoneNumber
            );
        }
        // FLIGHT ATTENDANT
        else if (type == 2) {
            String certification = readTextChoice("Safety certification",
                    new String[]{"DEMO-SAFETY-01", "SAFETY-A1", "SAFETY-A2"});
            String qualifications = readTextChoice("Qualifications",
                    new String[]{"Passenger service", "International routes", "First aid"});
            boolean firstAidCertified = readBooleanChoice("First aid certified");
            List<String> languages = readLanguagesWithOptions();
            int flightsCompleted = readIntChoice("Flights completed", new int[]{0, 120, 350});

            if (inputEnded) {
                return;
            }

            employee = new FlightAttendant(
                    name,
                    certification,
                    qualifications,
                    firstAidCertified,
                    languages,
                    flightsCompleted,
                    salary,
                    experience,
                    email,
                    phoneNumber
            );
        }
        // CABIN SUPERVISOR
        else {
            String certification = readTextChoice("Safety certification",
                    new String[]{"DEMO-SAFETY-02", "SAFETY-S1", "SAFETY-S2"});
            String supervisoryQualification = readTextChoice("Supervisory qualification",
                    new String[]{"Cabin team leadership", "Senior cabin supervisor"});
            int supervisorExperience = readIntChoice(
                    "Supervisory years of experience", new int[]{0, 5, 10});
            boolean firstAidCertified = readBooleanChoice("First aid certified");
            List<String> languages = readLanguagesWithOptions();
            int teamSize = readIntChoice("Team size", new int[]{5, 10, 15});

            if (inputEnded) {
                return;
            }

            employee = new CabinSupervisor(
                    name,
                    certification,
                    supervisoryQualification,
                    supervisorExperience,
                    firstAidCertified,
                    languages,
                    teamSize,
                    salary,
                    experience,
                    email,
                    phoneNumber
            );
        }

        saveEmployee(employee);
    }

    private boolean saveEmployee(Employee employee) {
        if (manager.addEmployee(employee)) {
            System.out.println("\nEmployee added successfully. ID: " + employee.getId());
            return true;
        } else {
            System.out.println("\nThis employee has already been added.");
            return false;
        }
    }

    private String readTextChoice(String fieldName, String[] options) {
        while (!inputEnded) {
            System.out.println("\n" + fieldName + ":");
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ". " + options[i]);
            }
            System.out.println((options.length + 1) + ". Enter a custom value");

            int choice = readInt("Choose an option: ");
            if (inputEnded) {
                return "";
            }
            if (choice >= 1 && choice <= options.length) {
                return options[choice - 1];
            }
            if (choice == options.length + 1) {
                if (fieldName.equals("Email")) {
                    return readEmail();
                }
                return readRequiredLine(fieldName + ": ", fieldName);
            }
            System.out.println("That option does not exist. Please choose again.");
        }
        return "";
    }

    private int readIntChoice(String fieldName, int[] options) {
        while (!inputEnded) {
            System.out.println("\n" + fieldName + ":");
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ". " + options[i]);
            }
            System.out.println((options.length + 1) + ". Enter a custom value");

            int choice = readInt("Choose an option: ");
            if (inputEnded) {
                return 0;
            }
            if (choice >= 1 && choice <= options.length) {
                return options[choice - 1];
            }
            if (choice == options.length + 1) {
                return readNonNegativeInt(fieldName + ": ", fieldName);
            }
            System.out.println("That option does not exist. Please choose again.");
        }
        return 0;
    }

    private double readDoubleChoice(String fieldName, double[] options) {
        while (!inputEnded) {
            System.out.println("\n" + fieldName + ":");
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ". " + options[i]);
            }
            System.out.println((options.length + 1) + ". Enter a custom value");

            int choice = readInt("Choose an option: ");
            if (inputEnded) {
                return 0;
            }
            if (choice >= 1 && choice <= options.length) {
                return options[choice - 1];
            }
            if (choice == options.length + 1) {
                return readNonNegativeDouble(fieldName + ": ", fieldName);
            }
            System.out.println("That option does not exist. Please choose again.");
        }
        return 0;
    }

    private boolean readBooleanChoice(String fieldName) {
        System.out.println("\n" + fieldName + ":");
        System.out.println("1. Yes");
        System.out.println("2. No");

        while (!inputEnded) {
            int choice = readInt("Choose an option: ");
            if (choice == 1) {
                return true;
            }
            if (choice == 2) {
                return false;
            }
            if (!inputEnded) {
                System.out.println("Please choose 1 or 2.");
            }
        }
        return false;
    }

    private List<String> readLanguagesWithOptions() {
        System.out.println("\nLanguages:");
        System.out.println("1. English, French");
        System.out.println("2. English, German");
        System.out.println("3. English, Spanish");
        System.out.println("4. Enter custom languages");

        while (!inputEnded) {
            int choice = readInt("Choose an option: ");
            if (choice == 1) {
                return Arrays.asList("English", "French");
            }
            if (choice == 2) {
                return Arrays.asList("English", "German");
            }
            if (choice == 3) {
                return Arrays.asList("English", "Spanish");
            }
            if (choice == 4) {
                return readLanguages();
            }
            if (!inputEnded) {
                System.out.println("Please choose a number from 1 to 4.");
            }
        }
        return Arrays.asList();
    }

    private List<String> readLanguages() {

        while (!inputEnded) {
            String input = readRequiredLine(
                    "Languages (separate with commas): ", "Languages"
            );
            if (inputEnded) {
                return Arrays.asList();
            }

            List<String> languages = Arrays.asList(input.split(",", -1));
            boolean valid = true;
            for (String language : languages) {
                if (language.trim().isEmpty() || language.trim().equalsIgnoreCase("null")) {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                for (int i = 0; i < languages.size(); i++) {
                    languages.set(i, languages.get(i).trim());
                }
                return languages;
            }
            System.out.println("Languages cannot be empty or null. Please enter the languages again.");
        }
        return Arrays.asList();
    }

    private String readEmail() {
        while (!inputEnded) {
            String email = readRequiredLine("Email: ", "Email");
            if (inputEnded) {
                return "";
            }
            if (email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
                return email;
            }
            System.out.println("Email must be a valid email address.");
        }
        return "";
    }

    private String readRequiredLine(String prompt, String fieldName) {
        while (!inputEnded) {
            String value = readLine(prompt);
            if (inputEnded) {
                return "";
            }
            if (value.isEmpty() || value.equalsIgnoreCase("null")) {
                System.out.println(fieldName + " cannot be empty or null. Please try again.");
            } else {
                return value;
            }
        }
        return "";
    }

    private int readNonNegativeInt(String prompt, String fieldName) {
        while (!inputEnded) {
            int value = readInt(prompt);
            if (inputEnded) {
                return 0;
            }
            if (value >= 0) {
                return value;
            }
            System.out.println(fieldName + " cannot be negative. Please try again.");
        }
        return 0;
    }

    private double readNonNegativeDouble(String prompt, String fieldName) {
        while (!inputEnded) {
            double value = readDouble(prompt);
            if (inputEnded) {
                return 0;
            }
            if (value >= 0) {
                return value;
            }
            System.out.println(fieldName + " cannot be negative. Please try again.");
        }
        return 0;
    }

    private void displayAll() {

        printEmployees(manager.getAllEmployees());
    }

    private void searchById() {

        String id = readLine("Employee ID: ").toUpperCase();
        if (inputEnded) {
            return;
        }

        Employee employee = manager.findById(id);

        if (employee == null) {
            System.out.println("No employee with ID " + id + ".");
        } else {
            System.out.println("\n" + employee.displayRoleDetails());
        }
    }

    private void removeEmployee() {

        String id = readLine("Employee ID: ").toUpperCase();
        if (inputEnded) {
            return;
        }

        if (manager.removeEmployee(id)) {
            System.out.println("Employee removed successfully.");
        } else {
            System.out.println("No employee with ID " + id + ".");
        }
    }

    private void displayByDepartment() {

        Department[] departments = Department.values();

        System.out.println("\nChoose department:");

        for (int i = 0; i < departments.length; i++) {
            System.out.println(
                    (i + 1) + ". " + departments[i].getDisplayName()
            );
        }

        int choice = readInt("Choose department: ");
        if (inputEnded) {
            return;
        }

        if (choice < 1 || choice > departments.length) {
            System.out.println("That department does not exist.");
            return;
        }

        printEmployees(
                manager.getEmployeesByDepartment(departments[choice - 1])
        );
    }

    private void printEmployees(List<Employee> employees) {

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\n========== EMPLOYEE DETAILS ==========");

        for (Employee employee : employees) {
            System.out.println(employee.displayRoleDetails());
            System.out.println("--------------------------------------");
        }
    }

    private String readLine(String prompt) {

        System.out.print(prompt);

        if (!scanner.hasNextLine()) {
            inputEnded = true;
            return "";
        }

        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {

        while (!inputEnded) {

            String text = readLine(prompt);
            if (inputEnded) {
                return 0;
            }

            Scanner lineScanner = new Scanner(text);
            if (lineScanner.hasNextInt()) {
                int value = lineScanner.nextInt();
                if (!lineScanner.hasNext()) {
                    lineScanner.close();
                    return value;
                }
            }
            lineScanner.close();
            System.out.println("Please enter a whole number.");
        }
        return 0;
    }

    private double readDouble(String prompt) {

        while (!inputEnded) {

            String text = readLine(prompt);
            if (inputEnded) {
                return 0;
            }

            Scanner lineScanner = new Scanner(text);
            if (lineScanner.hasNextDouble()) {
                double value = lineScanner.nextDouble();
                if (!lineScanner.hasNext() && Double.isFinite(value)) {
                    lineScanner.close();
                    return value;
                }
            }

            lineScanner.close();
            System.out.println("Please enter a valid number.");

        }
        return 0;
    }
}
