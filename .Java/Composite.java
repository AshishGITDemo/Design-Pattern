import java.util.*;

// Component
interface Employee {
    void showDetails();
}

// Leaf
class Developer implements Employee {
    private String name;

    public Developer(String name) {
        this.name = name;
    }

    public void showDetails() {
        System.out.println("Developer: " + name);
    }
}

// Leaf
class Manager implements Employee {
    private String name;

    public Manager(String name) {
        this.name = name;
    }

    public void showDetails() {
        System.out.println("Manager: " + name);
    }
}

// Composite
class Company implements Employee {

    private List<Employee> employees = new ArrayList<>();

    public void add(Employee e) {
        employees.add(e);
    }

    public void showDetails() {
        for(Employee e : employees) {
            e.showDetails();
        }
    }
}

// Main Class (same as file name)
public class Composite {

    public static void main(String[] args) {

        Employee dev1 = new Developer("Aman");
        Employee dev2 = new Developer("Ravi");

        Employee mgr1 = new Manager("Suresh");

        Company company = new Company();

        company.add(dev1);
        company.add(dev2);
        company.add(mgr1);

        company.showDetails();
    }
}