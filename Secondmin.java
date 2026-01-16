package com.rahuljava.app.dummy;

import java.util.Arrays;

public class Secondmin {
public static void main(String[] args) {
	int []arr= {31,13,42,2,67,10,32};
	int n=arr.length;
	int min=Integer.MAX_VALUE;
	int secondmin=Integer.MAX_VALUE;
	
	for(int i=0;i<n;i++) {
		if(arr[i]<min) {
			secondmin=min;
			min=arr[i];
		}
	 if(arr[i]<secondmin && arr[i]!=min) {
			secondmin=arr[i];
		}
	}
	System.out.println(secondmin);
	
//	Arrays.sort(arr);
//	System.out.println(arr[1]);
}
}
