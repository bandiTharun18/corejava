package assessment1;

public class ConstructorChaining {

	int accNo;
	String CustomerName;
	double balance;

	ConstructorChaining(int accNo, String CustomerName, double balance) {
		this(accNo, CustomerName);
		this.balance = balance;

	}

	ConstructorChaining(int accNo, String CustomerName) {
		this(accNo);
		this.CustomerName = CustomerName;

	}

	ConstructorChaining(int accNo) {
		this();
		this.accNo = accNo;
	}

	ConstructorChaining() {

		this.accNo = 0;
		this.CustomerName = "unknown";
		this.balance = 0;

	}

	void show() {
		System.out.println("Account number :" + accNo);
		System.out.println("Customer name :" + CustomerName);
		System.out.println("Balance in account :" + balance);
		System.out.println("    ");
	}

	public static void main(String[] args) {

		ConstructorChaining C = new ConstructorChaining();
		C.show();
		
		ConstructorChaining C1 = new ConstructorChaining(202502);
		C1.show();

		ConstructorChaining C2 = new ConstructorChaining(202501, "Natraj");
		C2.show();

		ConstructorChaining C3 = new ConstructorChaining(202502, "Tharun",150000);
		C3.show();
	}

}
