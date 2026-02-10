// Abstract class Employee
abstract class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    // Abstract method to calculate pay
    public abstract double calculatePay();
}

// FullTimeEmployee class
class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculatePay() {
        return monthlySalary;
    }
}

// PartTimeEmployee class
class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int hoursWorked, double hourlyRate) {
        super(name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}

// Main class to test
public class PayrollSystem {
    public static void main(String[] args) {
        Employee[] employees = new Employee[] {
            new FullTimeEmployee("Alice", 5000),
            new PartTimeEmployee("Bob", 80, 20),
            new FullTimeEmployee("Charlie", 6000),
            new PartTimeEmployee("Diana", 120, 25)
        };

        for (Employee emp : employees) {
            System.out.printf("%s's salary is: $%.2f\n", emp.name, emp.calculatePay());
        }
    }
}
