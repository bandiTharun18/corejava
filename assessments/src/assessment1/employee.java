package assessment1;

public class employee {

	void display() {
		
		System.out.println("employee 1 ");
		display1();
		display2();
		display3();
	}
	void display1() {
		
		System.out.println("employee 2");
	}
	static void display2() {
		
		System.out.println("employee 3");
		
	}
	static void display3() {
		
		System.out.println("employee 4");
	}
	public static void main(String[] args)
	{
		employee e=new employee();
	
		e.display();
	}
}