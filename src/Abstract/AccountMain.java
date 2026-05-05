package Abstract;
 
public class AccountMain {
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SavingsAccount sa = new SavingsAccount();
		sa.deposit(21212);
		System.out.println("Savings Account Intrest: " + sa.calculateInterest());
 
		
		CurrentAccount ca = new CurrentAccount();
		ca.deposit(21212);
		System.out.println("Current Account Intrest: " + ca.calculateInterest());
	}
 
}