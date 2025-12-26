package assessment1;

public class SwapTwoNumbersWithoutThirdVar {

	public static void main(String[] args) {

		int A=10;
		int B=20;
		
		System.out.println("Before A ="+A+"\n"+"Before B ="+B);
		System.out.println("                                 ");
		
		A=A+B;
		B=A-B;
		A=A-B;
		
		System.out.println("After A = "+A+"\n"+"After B = "+B);
	}

}
