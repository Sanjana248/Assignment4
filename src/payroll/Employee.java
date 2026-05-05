package payroll;
 
public class Employee {
	private String name;
	private double salary;
	public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}
	public String getName() {
		return name;
	}
	public double getSalary() {
		return salary;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public double calcBonus() {
		return salary * 0.05;
	}
	public void displayDetails() {
		System.out.println("Name: " + name);
		System.out.println("Salary: " + salary);
	}
}
 
 