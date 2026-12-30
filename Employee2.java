import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;
    private int yearsOfExperience;

    public Employee(int id, String name, String department, double salary, int yearsOfExperience) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }
public int getYearsOfExperience() {
        return yearsOfExperience;
    }
}

public class Employee2 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(1, "Alice", "IT", 80000, 5),
            new Employee(2, "Bob", "HR", 60000, 6),
            new Employee(3, "Charlie", "IT", 70000, 2)
        );

        // 1. Define the eligibility condition using Predicate
        Predicate<Employee> isEligibleForBonus = emp -> 
            "IT".equalsIgnoreCase(emp.getDepartment()) && emp.getYearsOfExperience() > 3;

        // 2. Process the stream to calculate total bonus payout
        double totalBonusPayout = employees.stream()
            .filter(isEligibleForBonus)              // Keep only eligible IT employees
            .mapToDouble(emp -> emp.getSalary() * 0.10) // Calculate 10% bonus as a primitive double
            .sum();                                  // Sum all bonuses (returns 0.0 if none match)

        System.out.println(totalBonusPayout); // Output: 8000.0
    }
}
