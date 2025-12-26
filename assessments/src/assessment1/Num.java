package assessment1;

import java.util.Scanner;

public class Num {
 
	public static void main(String[] args)
	{
		Scanner N=new Scanner(System.in);
	
		System.out.println("Enter the number :");
		
		int n=N.nextInt();
		
		int Middle=(n/10)%10;
		
		/*
		 * int Number=123; int Digit=(Number/10); int Middle=Digit%10;
		 */
		
		System.out.printf("The middle Number is: %d",Middle);
	}
}
