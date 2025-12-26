package assessment1;

import java.util.Scanner;

public class CharToInt {

	static Scanner SC = new Scanner(System.in);

	char AsciieValue(int A) 
	{

		System.out.println("The Value of the Argument :" + (char)A);
		System.out.println("------------------------------------");
		
		return (char) A;
	}

	int AsciieValue(char N) 
	{
		

		System.out.println("The value Of the Argument :" + (int)N);

		return N;
	}

	public static void main(String[] args) {

		CharToInt C = new CharToInt();

		System.out.println("Enter the Number :");
		int Number = SC.nextInt();
		C.AsciieValue(Number);
		
		System.out.println("Enter the character :");
		char Character = SC.next().charAt(0);
		C.AsciieValue(Character);

	}
	
}