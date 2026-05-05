package payroll;
 
public class Manager extends Employee{
 
	public Manager(String name, double salary) {
		super(name, salary);
		// TODO Auto-generated constructor stub
	}
	
	public double calcBonus() {
		return getSalary() * 0.10;
		
	}
 
}
 