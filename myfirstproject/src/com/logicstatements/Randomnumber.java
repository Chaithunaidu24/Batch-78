package com.logicstatements;

import java.util.Random;
import java.util.Scanner;

public class Randomnumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random rs = new Random();
		int rn = rs.nextInt(10)+1;
		int guess = 0;
		int chanches = 1;
		
		while(chanches<=3) {
			System.out.println("guess the number 1 to 10");
			guess = sc.nextInt();
			if(guess==rn) {
				System.out.println("congratulations! you guess the correct number");
				break;
			}
			else if(guess<rn) {
				System.out.println("Too Low! Try Again");
			}else {
					System.out.println("Too High! Try Again");
				}
			chanches++;
			
	}
		if(chanches>3) {
			System.out.println("game over!");
		}
		
	
	}

}
