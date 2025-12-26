package assessment1;

public class CopyConstructorP {
	int id;
	String name;
	String branch;

	CopyConstructorP(int id, String name, String branch) {

		this.id = id;
		this.name = name;
		this.branch = branch;

	}

	CopyConstructorP(CopyConstructorP cp) {

		this.id = cp.id;
		this.name = cp.name;
		this.branch = cp.branch;
	}

	void show() {
		System.out.println("Id of the student     :" + id);
		System.out.println("Name of the student   :" + name);
		System.out.println("Branch of the student :" + branch);
		System.out.println("               ");
	}

	public static void main(String[] args) {

		CopyConstructorP CP = new CopyConstructorP(100, "Tharun", "ECE");
		CP.show();

		CopyConstructorP CP1 = new CopyConstructorP(CP);
		CP1.id = 101;
		CP1.name = "Venkat";
		CP1.show();
		
		CopyConstructorP CP2 = new CopyConstructorP(CP);
		CP2.id = 102;
		CP2.name = "Vinay";
		CP2.branch="MCA";
		CP2.show();

	}

}