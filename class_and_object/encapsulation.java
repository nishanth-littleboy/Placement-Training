package class_and_object;

class BankAccount {
	private double balance;

	public double getBalance() {
		return balance;
	}

	public void deposit(double amount) {
		if (amount > 0) {
			balance = balance + amount;
			System.out.println("Amount deposited");
		} else {
			System.out.println("Amount Invalid");
		}
	}

	public void withdraw(double amount) {
		if (amount > 0 && amount <= balance) {
			balance = balance - amount;
			System.out.println("Withdraw succesfully");
		} else {
			System.out.println("Insufficient balance");
		}
	}
}

public class encapsulation {

	public static void main(String[] args) {
		BankAccount account = new BankAccount();

		account.deposit(1000);
		account.withdraw(2000);
		System.out.println(account.getBalance());
	}
}