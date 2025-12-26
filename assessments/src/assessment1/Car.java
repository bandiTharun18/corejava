package assessment1;


class Vehicle{
	
	String brand;
	
	Vehicle(String brand)
	{
		
		this.brand=brand;
		System.out.println("Parent constructor called");
	}
}
public class Car extends Vehicle {
	
	int modelYear;
	
	Car(String brand,int modelYear){
		 
		super(brand);
		this.modelYear=modelYear;
		System.out.println("Child constructor called");
		
	}
	
	void show() {
		
		System.out.println("CAR DETAILS");
		System.out.println("Brand of the car :"+brand);
		System.out.println("Model year of the car :"+modelYear);
	}
	

	public static void main(String[] args) {
		
		System.out.println("Main method called");
		
		Car C=new Car("Tata",2025);
		C.show();
		

	}

}
