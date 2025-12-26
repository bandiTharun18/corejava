package assessment1;

import java.util.Scanner;

public class EligbleForScholarship {
	
	static Scanner Sc=new Scanner(System.in);
		
	int percentage;;
	
	int marks;;
	
	void display() 
	{
		
		if(percentage >=75 && marks >= 60) 
		{
			System.out.println("Congractulations Eligble for scholarShip ");
		}
		else
		{
			System.out.println("Better luck next time  Not eligble for scholarship ");
		}
	}
	

	public static void main(String[] args) {

		EligbleForScholarship E=new EligbleForScholarship();
		
		System.out.println("Enter the atendence percentage Of student :");
		
		E.percentage=Sc.nextInt();
		
		System.out.println("Enter the mars of the student :");
		
		E.marks=Sc.nextInt();
		
		E.display();
	}

}
