import java.util.*;

public class Main {
abstract static class Employee {
String name;
Employee(String name) {
this.name = name;
}
abstract double calculatePay();
void display() {
System.out.println("Employee Name: " + name);
System.out.println("Salary: " + calculatePay());
System.out.println("---------------------");
}
}
static class FullTimeEmployee extends Employee {
double monthlySalary;
FullTimeEmployee(String name, double monthlySalary) {
super(name);
this.monthlySalary = monthlySalary;
}
double calculatePay() {
return monthlySalary;
}
}
static class PartTimeEmployee extends Employee {
double hourlyRate;
int hoursWorked;
PartTimeEmployee(String name, double hourlyRate, int hoursWorked) {
super(name);
this.hourlyRate = hourlyRate;
this.hoursWorked = hoursWorked;
}
double calculatePay() {
return hourlyRate * hoursWorked;
}
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter full-time employee name: ");
String ftName = sc.nextLine();
System.out.print("Enter monthly salary: ");
double ftSalary = sc.nextDouble();
sc.nextLine(); // consume leftover newline
Employee e1 = new FullTimeEmployee(ftName, ftSalary);
System.out.print("Enter part-time employee name: ");
String ptName = sc.nextLine();
System.out.print("Enter hourly rate: ");
double hourlyRate = sc.nextDouble();
System.out.print("Enter hours worked: ");
int hoursWorked = sc.nextInt();
Employee e2 = new PartTimeEmployee(ptName, hourlyRate, hoursWorked);
System.out.println("\n--- Payroll Details ---");
e1.display();
e2.display();
sc.close();
}
}