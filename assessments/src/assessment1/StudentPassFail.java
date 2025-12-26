package assessment1;

import java.util.Scanner;

public class StudentPassFail {

	public static void main(String[] args) {

		
		Scanner SC=new Scanner(System.in);
		
		System.out.println("Enter the marks of the student : ");
		
		int marks=SC.nextInt();
		
		String PorF=(marks>=40)?"pass":"fail";
		
		System.out.println("Marks Obtained : "+marks+" Student : "+PorF);
	}

}
