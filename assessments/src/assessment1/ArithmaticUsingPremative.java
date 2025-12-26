package assessment1;

public class ArithmaticUsingPremative {

	void add(int a,int b) {
		System.out.println("Addition of       a+b       :"+(a+b));
	}
	void sub(byte a,byte b) {
		System.out.println("Subtraction of    a-b       :"+(a-b));
	}
	void mul(short a,short b) {
		System.out.println("Multiplication of a*b       :"+(a*b));
	}
	void div(float a,float b) {
		System.out.println("Division of       a/b       :"+(a/b));
	}
	public static void main(String[] args) {
		
		ArithmaticUsingPremative H=new ArithmaticUsingPremative ();
		
		H.add(10, 15);
		H.sub((byte)126, (byte)120);
		H.mul((short)200,(short)20);
		H.div(20.2f,2.0f);			
	}
}