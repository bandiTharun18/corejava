package assessment1;

import java.util.Scanner;

public class EvenOrOdd {
	
	static void EvenNumOrOddNum(int number) {
		
		if(number % 2 == 0) {
			System.out.println(number +": is Even Number ");
		}
		else
		{
			System.out.println(number +": is Odd Number ");
		}
	}

	public static void main(String[] args) {

		Scanner Sc = new Scanner(System.in);

		System.out.println("Enter the nuber :");

		int a = Sc.nextInt();

		EvenNumOrOddNum(a);

		Sc.close();

		
	}

}
