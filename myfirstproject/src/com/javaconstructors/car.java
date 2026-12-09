package com.javaconstructors;
class vehicle{
	String model;
	String brand;
	double price;
	
}
public class car extends vehicle {
	car(){
		
	}
	car(String model,String brand,double price)	{
	this.model = model;
	this.brand = brand;
	this.price = price;
	}
	
	public static void main(String[] args) {
		System.out.println("main method started from car ");

		car c1 = new car();
		c1.carinfo();

	}
	public class electriccar extends car{
		
	}
	void carinfo(){
		

	}

}