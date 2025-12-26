package assessment1;

public class Employeee {

	int empId;
	String name;
	double salary;
	static String company = "Tech Soft Pvt Ltd";

	Employeee(int empId, String name, double salary) {

		this.empId = empId;
		this.name = name;
		this.salary = salary;
	}
	Employeee(Employeee emp) {
		this.empId = emp.empId;
		this.name = emp.name;
		this.salary = emp.salary;
	}
	void show() {
		System.out.println("Name of the Company :" + company);
		System.out.println("The id of the employee :" + empId);
		System.out.println("The name of the company :" + name);
		System.out.println("The salary of the employee :" + salary);
		System.out.println("                       ");
	}
	public static void main(String[] args) {

		Employeee E = new Employeee(1000, "Tharun", 250000);
		E.show();

		Employeee E1 = new Employeee(E);
		E1.salary = 300000;
		E1.show();

	}

}
