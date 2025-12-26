package assessment1;

public class NumberOfHundreds {
	
	
	public static void main(String[] args) {
		
		int Num=543;
		int Hundrends=Num/100;
		int Tens=(Num/10)%10;
		int Ones=Num%10;
		System.out.println("Number   :"+Num+" \n"+"Hundreds :"+Hundrends+"\n"+"Tens     :"+Tens+"\n"+"Ones     :"+Ones);
	}
}