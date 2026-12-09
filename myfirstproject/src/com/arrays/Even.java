package com.arrays;

import java.util.Scanner;

public class Even {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size");
		int size=sc.nextInt();
		int numbers [] = new int[size];
		int even = 0;
		int odd = 0;
		System.out.println("enter the number");

		for (int i=0;i<numbers.length;i++) {
			if (numbers[i]%2==0) {
				even++;
			}else {
				odd++;
			}
		}
		System.out.println("even number:"+even);
		System.out.println("odd number:"+odd);

	}

}
