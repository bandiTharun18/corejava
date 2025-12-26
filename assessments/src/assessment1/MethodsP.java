package assessment1;

public class MethodsP {

	void add(int a, int b) 
	{
		int c = a + b;
		System.out.println("Sum of a+b : " + c);
		sub(c, 40);
	}
	void sub(int a, int b) 
	{
		int c = a - b;
		System.out.println("Sub of a-b :" + c);
		mul(c, 40);
	}
	void mul(int a, int b) 
	{
		int c = a * b;
		System.out.println("Mul of a*b :" + c);
		div(c, 40);
	}
	void div(int a, int b) 
	{
		int c = a / b;
		System.out.println("division of a/b :" + c);
		mod(c, 40);
	}
	void mod(int a, int b) 
	{
		int c = a % b;
		System.out.println("mod of a%b :" + c);
	}
	public static void main(String[] args) {
		MethodsP arithmatic = new MethodsP();
		arithmatic.add(40, 20);
	}
}