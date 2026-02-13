package starter;

public class BankAccount {
	private String acc_name;
	private long acc_number;
	private double acc_balance;

	public BankAccount(String acname,long acnum,double acbalance) {
		this.acc_name = acname;
		this.acc_number = acnum;
		
		if(acbalance < 0) {
			throw new IllegalArgumentException("The initial Balance cannot be negative");
		}
	}
	public static void main(String[] args) {
		BankAccount myAccount = new BankAccount("Yash",123456789,0);
		System.out.println(myAccount.acc_name);
		myAccount.deposit(15000);
		myAccount.withdraw(4700);
		myAccount.getBalance();
		myAccount.displayAccountDetails();
		
	}
	public void deposit(double amount) {
		if(amount > 0) {
			this.acc_balance += amount;
		}
	}
	public void withdraw(double amount) {
		if((amount>0) && (amount <= this.acc_balance)) {
			this.acc_balance -= amount;
		}
		if(amount<500) {
			System.out.println("Maintain 500 as minimum balance");
		}
	}
	public double getBalance() {
		return this.acc_balance;		
		}
	public void displayAccountDetails() {
		System.out.println(this.acc_name);
		System.out.println(this.acc_number);
		System.out.println(this.acc_balance);
		
	}


}
