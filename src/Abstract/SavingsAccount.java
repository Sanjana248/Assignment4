package Abstract;
 
public class SavingsAccount extends account {
 
	@Override
	public double calculateInterest() {
		// TODO Auto-generated method stub
		return balance * 0.04;
 
	}
 
}