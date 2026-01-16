package com.rahuljava.app.dummy;

public class LinearSearch {

	public static void main(String[] args) {
		int []arr= {13,1,2,3,4,5,6,23,12};
		int key=12;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==key) {
				System.out.println(i);
			}
			
		}
		

	}

}
