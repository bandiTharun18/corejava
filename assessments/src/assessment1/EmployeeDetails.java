
/*Write a Java program with a class employee using fields empid, empname, salary 
Initialize the employee data at the time of variable declaration.
Whenever an object is created, the program should automatically:
1. Add 10% bonus to the salary
2. Display the employee details immediately*/
package assessment1;

public class EmployeeDetails {
	
	//String empId="20F11A0408";
	//String empName="Tharun Kumar";
	//static double salary=50000;
	
	String empId;
	String empName;
	double salary;
	
	
	EmployeeDetails(String Id,String name,double sal){
		empId=Id;
		empName=name;
		salary=sal;

	    salary=salary+salary*(0.10);
		System.out.println("Id of the employee :"+empId);
		System.out.println("Name of the employee :"+empName);
		System.out.println("The salary incremented by 10% :"+salary);
		System.out.println("-----------------------------------------");
	}
	public static void main(String[] args) {
		
		EmployeeDetails e=new EmployeeDetails("Emp1","Tharun",50000);
		EmployeeDetails e1=new EmployeeDetails("Emp2","Arun",45000);
		EmployeeDetails e2=new EmployeeDetails("Emp3","Hari",65000);
		EmployeeDetails e3=new EmployeeDetails("Emp4","Bharath",35000);
		EmployeeDetails e4=new EmployeeDetails("Emp5","Vinay",45000);
	}
}