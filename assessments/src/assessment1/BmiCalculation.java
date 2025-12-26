package assessment1;

import java.util.Scanner;

public class BmiCalculation {

	public static void main(String[] args) {

		/*Scanner BMS=new Scanner(System.in);
		
		System.out.println("Enter the Height of the person : ");
		
		double Height=BMS.nextDouble();
		
		System.out.println("Enter the weight of the person : ");
		
		double Weight=BMS.nextDouble();
		
		 double height=Height*0.3048;
		 
		double Bms=Weight/(height*height);
		
		int bms=(int)Bms;
		
		System.out.println("The BMS of the person : "+bms);*/
		
		double height = 5.6;
		double Height = (0.3048)*height;
		double weight= 80;
		double BMI=weight/(Height*Height);
		int bmi=(int)BMI;
		
		System.out.println("The BMI is : "+bmi);
	
	}
}