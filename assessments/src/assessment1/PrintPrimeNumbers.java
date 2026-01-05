package assessment1;

import java.util.Scanner;

public class PrintPrimeNumbers {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = sc.nextInt();

		int alternateNum=0;
		
		System.out.print("PRIME NUMBERS B/W "+num+" : ");
		for (int i = 2; i <= num; i++) 
		{
			boolean isPrime = true;
			
			for (int j = 2; j < i; j++) 
			{

				if (i % j == 0) 
				{

					isPrime = false;
				}
			}
			if (isPrime) 
			{
				System.out.print(i+" ");
			}
		}
		System.out.println();

		System.out.print("ALTERNATE PRIME NUMBERS B/W "+num+" : ");

		for (int i = 2; i <= num; i++) 
		{
			boolean isPrime = true;
			
			for (int j = 2; j < i; j++) 
			{

				if (i % j == 0) 
				{

					isPrime = false;
				}
			}
			if (isPrime) 
			{
				alternateNum++;
				
				if(alternateNum%2!=0) {
					System.out.print(i+" ");

				}
			}
		}
		sc.close();
	}
}