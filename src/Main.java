import java.util.ArrayList;
import java.util.List;
import crewvia.enums.EmploymentStatus;
import crewvia.manager.StaffManager;
import crewvia.model.CabinSupervisor;
import crewvia.model.FlightAttendant;
import crewvia.model.Pilot;

public class Main {

    public static void main(String[] args) {

        StaffManager manager = new StaffManager(
                "John Smith",
                "M001"
        );

        loadSampleData(manager);

        new StaffConsole(manager).run();
    }

    private static void loadSampleData(StaffManager manager) {
        List<String> attendantLanguages = new ArrayList<>();
        attendantLanguages.add("English");
        attendantLanguages.add("French");

        manager.addEmployee(new Pilot(
                "Ada Lovelace",
                "ATPL-1001", 4200,
                "ATPL", "Boeing 737",
                12000, 15,
                "ada@airline.com", "+355691111111"
        ));

        Pilot suspendedPilot = new Pilot(
                "Katherine Johnson",
                "ATPL-1002", 3100,
                "ATPL", "Airbus A320",
                11000, 12,
                "katherine@airline.com", "+355692222222"
        );

        suspendedPilot.setStatus(EmploymentStatus.SUSPENDED);
        manager.addEmployee(suspendedPilot);

        List<String> supervisorLanguages = new ArrayList<>();
        supervisorLanguages.add("English");
        supervisorLanguages.add("German");

        manager.addEmployee(new FlightAttendant(
                "Alan Turing",
                "SAFETY-A1", "International routes",
                true, attendantLanguages,
                350, 3500, 5,
                "alan@airline.com", "+355693333333"
        ));

        manager.addEmployee(new CabinSupervisor(
                "Grace Hopper",
                "SAFETY-S1", "Senior cabin supervisor",
                12, true,
                supervisorLanguages,
                15,
                6500, 12,
                "grace@airline.com", "+355694444444"
        ));
    }
}
