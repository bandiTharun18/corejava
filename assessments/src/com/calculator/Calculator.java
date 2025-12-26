package com.calculator;

public class Calculator {
 
	void add(int a, int b) {
		System.out.println("Addition of a + b = "+(a+b));
	}
	void sub(int a, int b) {
		System.out.println("Subtraction of a - b = "+(a-b));
	}
	void mul(int a, int b) {
		System.out.println("Multiplication of a * b = "+(a*b));
	}
	void div(int a, int b) {
		System.out.println("Division of a % b = "+(a%b));
	}
	public static void main(String[] args) {
		
		Calculator c=new Calculator();
		
		c.add(6, 7);
		c.sub( 8, 4);
		c.mul( 5, 4);
		c.div( 8, 2);
		
	}
}
