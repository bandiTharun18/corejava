package assessment1;

public class movie
{
	
	 static int count =0;
	
	{
		count++;
	}
	
	public static void main(String[] args)
	{
		
		movie t  = new movie();
		movie t1 = new movie();
		movie t2 = new movie();
		movie t3 = new movie();
		movie t4 = new movie();
		
		System.out.println("The count of the objects : "+count);
	
	}

}
