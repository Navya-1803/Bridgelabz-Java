
package Annotation;

// Parent class
class Employee {

    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    double calculateBonus() {
        return salary * 0.05;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

// Manager class
class Manager extends Employee {

    Manager(String name, double salary) {
        super(name, salary);
    }

    // Overrides the parent class method
    @Override
    double calculateBonus() {
        return salary * 0.20;
    }
}

// Developer class
class Developer extends Employee {

    Developer(String name, double salary) {
        super(name, salary);
    }

    // Overrides the parent class method
    @Override
    double calculateBonus() {
        return salary * 0.15;
    }
}

public class EmployeeOverrideDemo {

    public static void main(String[] args) {

        Employee manager = new Manager("Rahul", 80000);
        Employee developer = new Developer("Priya", 60000);

        System.out.println("===== EMPLOYEE DETAILS =====");

        manager.displayDetails();
        System.out.println("Bonus: " + manager.calculateBonus());

        System.out.println();

        developer.displayDetails();
        System.out.println("Bonus: " + developer.calculateBonus());
    }
}
