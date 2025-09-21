public class Main {
	public static void main(String[] args) {
		// Test Employee
		Employee e = new Employee();
		e.setFirstName("Alice");
		e.setLastName("Johnson");
		e.setEmployeeID(1001);
		e.setSalary(55000.00);

		e.employeeSummary();

		System.out.println();

		// Test Manager
		Manager m = new Manager();
		m.setFirstName("Bob");
		m.setLastName("Smith");
		m.setEmployeeID(2001);
		m.setSalary(85000.00);
		m.setDepartment("Engineering");

		m.employeeSummary();
	}
}

