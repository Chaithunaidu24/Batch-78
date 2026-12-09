//package com.arrays;
//
//public class Array {
//
//	public static void main(String[] args) {
//		System.out.println("main method called");
//		int arr[]= {1,0,2,0,6,9,1,0,9};
//		int n=0;
//		for(int i=0;i<arr.length;i++) {
//			if(arr[i]!=0) {
//				System.out.println(i+"");
//				n++;
//				
//			}
//				
//			
//		}
//		for(int i=0;i<arr.length-n;i++) {
//	        System.out.println("0");
//
//		}
//	}
//
//}


package com.arrays;

public class Array {

    public static void main(String[] args) {

        System.out.println("main method started");

        int arr[] = {1,0,2,0,6,9,0,0,6,0,0};

        int j = 0;

        for(int i = 0; i < arr.length; i++) {

            if(arr[i] != 0) {

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                j++;
            }
        }

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}