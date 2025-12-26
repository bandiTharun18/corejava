package assessment1;

public class constructorAssessment {

	int id;
	String name;
	int sal;

	constructorAssessment(int id, String name) {

		this.id = id;
		this.name = name;

	}

	constructorAssessment(int id, String name, int sal) {
		this.id = id;
		this.name = name;
		this.sal = sal;
	}

	void Show() {

		System.out.println("employee id :" + id);
		System.out.println("employee name :" + name);
		System.out.println("employee salary :" + sal);
	}

	public static void main(String[] args) {

		constructorAssessment cs = new constructorAssessment(20, "Tharun");
		cs.Show();
		constructorAssessment cs1 = new constructorAssessment(21, "Vinay", 250000);
		cs1.Show();

		constructorAssessment cs2 = new constructorAssessment(22, "Bharath");
		cs2.Show();

		constructorAssessment cs3 = new constructorAssessment(23, "Rajiv", 550000);
		cs3.Show();

	}

}
