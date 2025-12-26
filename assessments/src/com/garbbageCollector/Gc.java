package com.garbbageCollector;

public class Gc {
	
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Garbbage collector sujjecsted to remove unused or unrefferenced ");
	}
	static void method() {
		
		Gc g4=new Gc();
	}
	public static void main(String[] args) {

		Gc g=new Gc();
		Gc g1=new Gc();
		Gc g2=new Gc();
		Gc g3=new Gc();
		
		g=null; //Doing nullify
		
		g1=g2; //Assigning one to another variable
		
		new Gc();  //Creating anonymous object
		
		method(); //calling static method
		
		System.gc();
	
	}

}
