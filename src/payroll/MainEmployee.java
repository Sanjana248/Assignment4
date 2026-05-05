package payroll;
 
public class MainEmployee {
 
	public static void main(String[] args) {
		Employee emp1 = new Manager("Rohit sharma", 80000);
		Employee emp2 = new developer("Virat kohli", 60000);
		
		System.out.println("Manager Details");
		emp1.displayDetails();
		System.out.println("Bonus : " + emp1.calcBonus());
		
		System.out.println("DEvoloper Details");
		emp2.displayDetails();
		System.out.println("Bonus : " + emp2.calcBonus());
 
 
	}
 
}
 
 