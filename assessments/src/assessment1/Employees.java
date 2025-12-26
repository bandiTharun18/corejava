package assessment1;

class person 
{
	String name;
	int age;
	person(String name, int age) 
	{
		this.name = name;
		this.age = age;
	}
}
public class Employees extends person 
{
	String designation;
	int id;
	double salary;
	Employees(String name, int age, String designation, int id, double salary) 
	{
		super(name, age);
		this.designation = designation;
		this.id = id;
		this.salary = salary;
	}
	void show() 
	{
		System.out.println("The name of the employee :" + name);
		System.out.println("The age of the employee :" + age);
		System.out.println("The designation of the employee :" + designation);
		System.out.println("The id of the employee :" + id);
		System.out.println("The salary of the employee :" + salary);
	}
	public static void main(String[] args) 
	{
		Employees EMP = new Employees("Tharun", 23, "Java Developer", 202601, 2400000);
		EMP.show();
	}
}