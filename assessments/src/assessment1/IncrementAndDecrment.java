package assessment1;

public class IncrementAndDecrment {

	public static void main(String[] args) {

		
		int p=3;
		int q=6;
		
		int r=p++ + --q + ++p + q--;
		
		System.out.println("first value  :"+r);
		
		int a=5;
		
		int b= ++a + a++ + --a;
		
		System.out.println("Second value :"+b);
	}

}
