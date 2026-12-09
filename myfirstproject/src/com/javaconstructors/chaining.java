package com.javaconstructors;

public class chaining {
	String brand;
	String model;
	double price;
	String color;
	int year;

	chaining() {
		this("unknown");	}

	
	chaining(String model) {
		this(model, "unknown");	}

	chaining(String model, String brand) {
		this(model, brand, "unknown");

	}

	chaining(String model, String brand, String color) {
		this(model, brand, color, 0.0);

	}

	chaining(String model, String brand, String color, double price) {
		this(model, brand, color, price, 2020);
	}

	chaining(String model, String brand, String color, double price, int year) {
		System.out.println("Five arg constructor called ");
		this.model = model;
		this.price = price;
		this.brand = brand;
		this.color = color;
		this.year = year;
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		System.out.println("Welcome to rithanya mobiles");

		chaining c = new chaining();
		c.chainingInfo();
		

		chaining c1 = new chaining("oppo");
    	c1.chainingInfo();

		System.out.println(c1.model);
	    chaining c2 = new chaining("5g", "vivo");
		c2.chainingInfo();

		chaining c3 = new chaining("5g", "redmi", "Red");
		c3.chainingInfo();

	    chaining c4 = new chaining("5g", "realme", "Red", 1400000.00);
    	c4.chainingInfo();

		chaining c5 = new chaining("18 pro", "iphone", "White", 1500000.00, 2026);
		c5.chainingInfo();
		System.out.println("main method ended");
	}

	void chainingInfo() {
		System.out.println("****************************");
		System.out.println("Brand of the mbl : " + brand);
		System.out.println("Model of the mbl : " + model);
		System.out.println("Price of the mbl : " + price);
		System.out.println("Color of the mbl : " + color);
		System.out.println("Year of the mbl : " + year);


	
	}

}
