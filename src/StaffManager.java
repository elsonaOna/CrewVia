import java.util.ArrayList;
import java.util.List;
import crewvia.enums.Department;
import crewvia.model.Employee;

public class StaffManager {

    private final List<Employee> employees = new ArrayList<>();

    private final String managerName;
    private final String managerId;
    private long nextEmployeeNumber = 1;

    public StaffManager(String managerName, String managerId) {

        if (managerName == null || managerName.isBlank() || managerName.trim().equalsIgnoreCase("null")) {
            throw new IllegalArgumentException("Manager name cannot be empty.");
        }
        if (managerId == null || managerId.isBlank() || managerId.trim().equalsIgnoreCase("null")) {
            throw new IllegalArgumentException("Manager ID cannot be empty.");
        }

        this.managerName = managerName.trim();
        this.managerId = managerId.trim();
    }

    public String getManagerName() {
        return managerName;
    }

    public String getManagerId() {
        return managerId;
    }

    public boolean addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        if (employees.contains(employee)) {
            return false;
        }
        if (nextEmployeeNumber <= 0) {
            throw new IllegalStateException("No employee IDs remain available.");
        }
        String employeeNumber = String.valueOf(nextEmployeeNumber);
        while (employeeNumber.length() < 4) {
            employeeNumber = "0" + employeeNumber;
        }
        employee.assignId("EMP-" + employeeNumber);
        nextEmployeeNumber++;
        employees.add(employee);
        return true;
    }

    public Employee findById(String id) {
        if (id == null) {
            return null;
        }

        String wanted = id.trim();

        for (Employee employee : employees) {
            if (employee.getId().equalsIgnoreCase(wanted)) {
                return employee;
            }
        }
        return null;
    }

    public boolean removeEmployee(String id) {
        Employee employee = findById(id);

        if (employee == null) {
            return false;
        }

        return employees.remove(employee);
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public List<Employee> getEmployeesByDepartment(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null.");
        }

        List<Employee> result = new ArrayList<>();

        for (Employee employee : employees) {
            if (employee.getDepartment() == department) {
                result.add(employee);
            }
        }

        return result;
    }

    public int getEmployeeCount() {
        return employees.size();
    }
}

