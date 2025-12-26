package assessment1;

import java.util.Scanner;

public class CheckBalance {

	static int Balance = 5000;

	static void CheckingBalance() {
		System.out.println("The balance amount is :" + Balance);
		System.out.println("                                ");
	}

	int deposite(int amount) {
		//System.out.println("the Deposited amount is :" + amount);
		Balance = amount + Balance;
		System.out.println("The Total amount : " + Balance);
		return amount;
	}

	int withdraw(int amount) {
		System.out.println("The withdrawl amount :"+amount);
		Balance = Balance - amount;
		//System.out.println("The Total amount : " + Balance);
		return Balance;
	}

	public static void main(String[] args) {

		CheckBalance B = new CheckBalance();

		Scanner H = new Scanner(System.in);

		CheckingBalance();

		System.out.println("Enter the Deposite amount :");
		int D = H.nextInt();
		int Deposite = B.deposite(D);
		System.out.println("The Deposited amount is :" + Deposite);
		System.out.println("                                ");

		System.out.println("Enter the withdraw Amount :");
		int F = H.nextInt();
		int Withdraw = B.withdraw(F);
		System.out.println("                                ");
		System.out.println("The Remaining Amount :" + Withdraw);

	}

}
