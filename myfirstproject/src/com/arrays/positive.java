package com.arrays;

public class positive {

	public static void main(String[] args) {
		System.out.println("main method started");
		int numbers[]= {1,2,3,4,5,6,7,8,9};
		int positive = 0;
		int negative=0;
		for(int i=0;i<numbers.length;i++) {
			if(numbers[i]>0) {
				positive++;
			}else {
				negative++;
			}
		}
		System.out.println("positive numbers: "+positive);
		System.out.println("Negative numbers: "+negative);

	}

}
