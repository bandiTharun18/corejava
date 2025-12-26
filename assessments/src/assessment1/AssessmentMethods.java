package assessment1;

public class AssessmentMethods {
	
	String welcome() {
		return "welcome to LIC";
	}
	
	int premium() {
		return 1200;
	}
	int dailyRate() {
		return 500;
	}
	int baseSalary(int days) {
		
		int T=dailyRate()*days;
		return T;
	}
	int TotalAount(int days) {
		
		int total=baseSalary(days)+premium();
		return total;
	}
	public static void main(String[] args)
	{
		AssessmentMethods H=new AssessmentMethods();
		System.out.println(H.welcome());
		System.out.println(H.TotalAount(10));
	}

}
