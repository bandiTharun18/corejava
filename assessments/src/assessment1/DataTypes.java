package assessment1;

public class DataTypes {
	
	void dataTypes()
	{
		byte a=125;
		byte a1=(byte)129;
		short b=13247;
		int c=87654398;
		long c1=89778976;		
		float d=20.87f;
		double d1=25.2345d;
		char e='A';
		boolean f = false;
		
		System.out.println(a+"\n"+a1+"\n"+b+"\n"+c+"\n"+c1+"\n"+d+"\n"+d1+"\n"+e+"\n"+f);
	}
	public static void main(String[] args) {
		
		DataTypes D=new DataTypes();
		D.dataTypes();	
	}
}