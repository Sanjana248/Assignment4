package Abstract;
 
public abstract class account {
	double balance;
	
	public void deposit(double amount) {
		balance += amount;
	}
	public abstract double calculateInterest();
}
 