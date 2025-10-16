package methods;

public class bank {

	static int currentBalance = 1000;

	public static void greetCustomer() {
		
		System.out.println("Hello, Welcome to the Banking");
		
	}

	public void deposit(int amount) {
 
	
		currentBalance = currentBalance + amount;
		System.out.println("Amount deposited sucessfully");
	}

	public static void withdrawal(int amount) {

		currentBalance = currentBalance - amount;
		System.out.println("Amount Withdrawn sucessfully");
	}

	public int getcurrentBalance() {

		return currentBalance;
	}

	public static void main(String[] args) {
		bank Bank = new bank();
		greetCustomer();
		System.out.println("current Balance is :" +Bank.getcurrentBalance());
		Bank.deposit(500);
		System.out.println("current Balance is :" +Bank.getcurrentBalance());
	    withdrawal(200);
	    System.out.println("current Balance is :" +Bank.getcurrentBalance());
	}

}
