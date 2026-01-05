package assessment1;

public class countOfNumbers {

	public static void main(String[] args) {

		int number = 122334;
		int digit = 2;
		int count = 0;
		int sum=0;

		for (int i = number; i >= 1; i = i / 10) 
		{
			int c = i % 10;
			
			sum=sum+c;
			
			if (digit == c) 
			{
				count++;
			}
		}
		System.out.println("Count of "+digit+" = "+count);
		System.out.println("sum of the "+number+" = "+sum);

	}
}