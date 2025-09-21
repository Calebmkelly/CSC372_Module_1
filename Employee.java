public class Employee {
    private String firstName;
    private String lastName;
    private int employeeID;
    private double salary;

    // Constructor - initialize salary to zero
    public Employee() {
        this.salary = 0.0;
    }

    // Getters and setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // employeeSummary method - prints all attributes
    public void employeeSummary() {
        System.out.println("Employee Summary:");
        System.out.println("First Name: " + (firstName != null ? firstName : "(not set)"));
        System.out.println("Last Name: " + (lastName != null ? lastName : "(not set)"));
        System.out.println("Employee ID: " + employeeID);
        System.out.println(String.format("Salary: $%.2f", salary));
    }
}
