# CrewVia
JAVA OOP PROJECT
<div align="center">

<h1>✈️ CrewVia</h1>

<br>

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Paradigm](https://img.shields.io/badge/Paradigm-Object--Oriented-0F766E?style=flat-square)
![IDE](https://img.shields.io/badge/IDE-Eclipse-2C2255?style=flat-square&logo=eclipseide&logoColor=white)
![Interface](https://img.shields.io/badge/Interface-Console-183B56?style=flat-square)
![Sprint](https://img.shields.io/badge/Sprint-01-0D9488?style=flat-square)

**An object-oriented approach to organizing the people behind every flight.**

[The idea](#01--check-in) · [Meet the crew](#02--meet-the-crew) · [Architecture](#03--flight-plan) · [Run the project](#04--boarding) · [OOP concepts](#05--under-the-hood) · [Team](#07--the-crew-behind-crewvia)

</div>

---

## 01 ✦ Check-in

Every flight depends on the people behind it. **CrewVia** is a Java console application designed to help airline managers and HR personnel manage employee records, organize staff by department and keep track of employment status.

| 👥 Staff management | 🧭 Organization | 📋 Records |
| :--- | :--- | :--- |
| Register, search and remove employees. | Filter staff by department and track the total count. | Store role-specific details and employment status. |

<div align="center">

| **3** | **2** | **4** | **7** |
| :---: | :---: | :---: | :---: |
| Staff roles | Departments | Employment statuses | Menu options |

</div>

## 02 ✦ Meet the crew

CrewVia represents three staff roles, each with its own responsibilities.

| Role | Department | Role-specific information | Simulated responsibilities |
| :--- | :--- | :--- | :--- |
| 👨‍✈️ **Pilot** | Flight Operations | License number, license type, aircraft type, flight hours | Fly the aircraft · Perform a pre-flight check |
| 🧑‍✈️ **Flight Attendant** | Cabin Services | Qualifications, flights completed | Serve passengers · Assist passengers |
| 🧑‍💼 **Cabin Supervisor** | Cabin Services | Supervisory qualification, experience, team size | Conduct briefings · Assign crew tasks |

All employees share an ID, name, department, status, salary, years of experience, email and phone number. Cabin crew also share safety certification, first-aid certification and languages.

The six role-specific action methods return simulation messages and require an **ACTIVE** employment status. They are implemented in the model classes, but are not currently separate console menu options.

## 03 ✦ Flight plan

### Class architecture

```mermaid
classDiagram
    direction TB
    class Employee {
        <<abstract>>
        +displayRoleDetails() String
    }
    class CabinCrew {
        <<abstract>>
        +displayRoleDetails() String
    }
    class Pilot {
        +flyAircraft() String
        +performPreFlightCheck() String
    }
    class FlightAttendant {
        +servePassengers() String
        +assistPassengers() String
    }
    class CabinSupervisor {
        +conductBriefing() String
        +assignCrewTasks() String
    }
    class StaffManager {
        +addEmployee(employee) boolean
        +findById(id) Employee
        +removeEmployee(id) boolean
        +getEmployeeCount() int
    }
    class StaffConsole {
        +run() void
    }
    Employee <|-- Pilot
    Employee <|-- CabinCrew
    CabinCrew <|-- FlightAttendant
    CabinCrew <|-- CabinSupervisor
    StaffManager "1" --> "0..*" Employee : manages
    StaffConsole --> StaffManager : uses
```

**Employee** and **CabinCrew** are abstract parent classes. **StaffManager** manages all staff through a single `List<Employee>` backed by an `ArrayList`, while **StaffConsole** handles user input and output.

### From launch to employee record

```mermaid
flowchart TD
    A["Main.java"] --> B["Create StaffManager and load sample data"]
    B --> C["StaffConsole: choose an option"]
    C --> D["Add / search / remove"]
    C --> E["Display / filter / count"]
    D --> F["StaffManager"]
    E --> F
    F --> G["List&lt;Employee&gt;"]
    G --> H["Employee records"]
    H --> I["StaffConsole: show result"]
    I --> C
    classDef active fill:#0F766E,color:#fff,stroke:#0F766E
    class A,C,I active
```

### Package organization

| Java package | Classes and purpose |
| :--- | :--- |
| `crewvia.app` | `Main` — starts the program; `StaffConsole` — menu and interaction |
| `crewvia.model` | `Employee`, `Pilot`, `CabinCrew`, `FlightAttendant`, `CabinSupervisor` |
| `crewvia.manager` | `StaffManager` — employee registry and operations |
| `crewvia.enums` | `Department`, `EmploymentStatus` — fixed sets of values |

## 04 ✦ Boarding

### Launch CrewVia

**Recommended:** Java 17 or later, Eclipse IDE.

```bash
git clone https://github.com/elsonaOna/CrewVia.git
```

1. Open or import the cloned Java project in Eclipse.
2. Select `crewvia.app.Main`.
3. Run it as a **Java Application**.

No external libraries or database are required for the current console implementation. Employee records are stored in memory for the duration of the program.

### Your first flight

The application starts with four sample employees so the management features can be demonstrated immediately.

```text
=== CrewVia - Airline Staff Management ===
1. Add an employee
2. Display all employees
3. Search for an employee by ID
4. Remove an employee
5. Display employees by department
6. Display total employees
7. Exit
Choose an option:
```

| Employee ID | Sample employee | Role | Status |
| :--- | :--- | :--- | :--- |
| `EMP-0001` | Ada Lovelace | Pilot | 🟢 ACTIVE |
| `EMP-0002` | Katherine Johnson | Pilot | 🔴 SUSPENDED |
| `EMP-0003` | Alan Turing | Flight Attendant | 🟢 ACTIVE |
| `EMP-0004` | Grace Hopper | Cabin Supervisor | 🟢 ACTIVE |

**Try it yourself:** choose option `1` to add an employee using preset or custom values. The manager assigns an ID automatically. Use option `3` to search by ID, option `5` to filter by department, or option `6` to view the new total.

## 05 ✦ Under the hood

The design brings the four main OOP principles together in one application.

| OOP principle | How CrewVia uses it |
| :--- | :--- |
| **Abstraction** | Abstract `Employee` and `CabinCrew` classes represent shared data and behavior. |
| **Inheritance** | Staff roles extend their parent classes and reuse fields and methods. |
| **Encapsulation** | Private fields, getters, validated setters and defensive copies protect object state. |
| **Polymorphism** | Different employee roles override `displayRoleDetails()` and respond differently through an `Employee` reference. |

### One reference type. Three different roles.

```java
for (Employee employee : employees) {
    System.out.println(employee.displayRoleDetails());
    System.out.println("--------------------------------------");
}
```

This loop runs inside the console's `printEmployees()` method. Java selects the appropriate overridden method at runtime, so pilots, flight attendants and supervisors each display their own role-specific information.

### Controlled employment status

| Status | Meaning |
| :--- | :--- |
| 🟢 `ACTIVE` | Active and available for duty |
| 🟡 `ON_LEAVE` | On approved leave |
| 🔴 `SUSPENDED` | Suspended from duty |
| ⚪ `INACTIVE` | No longer working for the airline |

The model checks employment status before allowing role-specific simulated duties. Input validation also prevents missing required text, invalid email addresses and negative numeric values where applicable.

## 06 ✦ Next destination

| 🟢 Sprint 1 — Console foundation | 🔵 Sprint 2 — Planned expansion |
| :--- | :--- |
| Employee class hierarchy and enums | Additional employee roles |
| Encapsulation, inheritance and polymorphism | Staff scheduling |
| Staff manager operations and console menu | Flight assignments |
| Integration and testing | Graphical user interface (GUI) and improvements |

Sprint 2 describes future work, not features available in the current application.

## 07 ✦ The crew behind CrewVia

| Team member | Initial responsibility |
| :--- | :--- |
| [Elsona Tushi](https://github.com/ElsonaOna) | Employee · Pilot · EmploymentStatus |
| [Evita Suloti](https://github.com/evitasuloti) | CabinCrew · FlightAttendant · Department |
| [Jonilda Tabaku](https://github.com/Jonildatabaku07-lgtm) | CabinSupervisor · StaffManager · StaffConsole |
|By everyone | Main |

All three members participate in testing, debugging and project integration.

---

<div align="center">

**CrewVia** · Object-Oriented Programming in Java

*Every great flight starts with a well-organized crew.*

[Back to top](#)

</div>