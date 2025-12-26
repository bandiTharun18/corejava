package assessment1;

import com.assessment4.Amount;

public class bank
{

	static int AccountNumber=200251105;
	{
		AccountNumber++;
	}
	void Banking(String AccountHolder,float AccountBalance)
	{
		
		System.out.println("Account Holder = "+AccountHolder);
		System.out.println("Account Number = "+AccountNumber);
		System.out.println("Account balance = "+AccountBalance);
		System.out.println(" ");
	}
	public static void main(String[] args) 
	{
		
		bank details1 = new bank();
		details1.Banking("Tharun", 112245);
		
		bank details2 = new bank();
		details2.Banking("Vinay", 12356);
		
		bank details3 = new bank();
		details3.Banking("Bharath", 64573);
		
		bank details4 = new bank();
		details4.Banking("Kesav", 76584);
			
		bank details5 = new bank();
		details5.Banking("Rajieve", 985546);
			
	}
}
