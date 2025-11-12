public class Employee {
    // Attributes
    private String name;
    private double salary;

    // Constructor to initialize both attributes
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Method to calculate annual salary
    public double annualSalary() {
        return salary * 12;
    }

    // Method to display employee details
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Monthly Salary: " + salary);
        System.out.println("Annual Salary: " + annualSalary());
    }

    // Main method to test the class
    public static void main(String[] args) {
        Employee emp1 = new Employee("Alice", 3500.0);
        emp1.display();

        System.out.println();

        Employee emp2 = new Employee("Bob", 4200.0);
        emp2.display();
    }
}
