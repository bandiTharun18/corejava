package assessment1;

import java.util.Scanner;

public class TerinaryOperator {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the Marks : ");
		int Marks=sc.nextInt();
		
		String grade=
				
			(Marks>=90 && Marks<=100)?"A":
			
			(Marks>=80 && Marks<90)?"B":
				
			(Marks>=70 && Marks<80)?"C":
				
			(Marks>=50 && Marks<70)?"D":
				
			(Marks>=35 && Marks<50)?"E":
				
			(Marks>=0 && Marks<60)?"Fail":"Invalid marks";
	
		System.out.println("Progress of the Student : "+grade+" grade");

		sc.close();
	}

}
