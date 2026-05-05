package payroll;
 
public class developer extends Employee{
 
	public developer(String name, double salary) {
		super(name, salary);
		// TODO Auto-generated constructor stub
	}
 
	public double calcBonus() {
		return getSalary() * 0.07;
	}
}
 
 
