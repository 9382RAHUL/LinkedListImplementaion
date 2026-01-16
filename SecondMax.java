package com.rahuljava.app.dummy;

public class SecondMax {
public static void main(String[] args) {
	int []arr= {2,3,54,23,12,34,67};
	int n=arr.length;
	int max=Integer.MIN_VALUE;
	int secondmax=Integer.MIN_VALUE;
	for(int i=0;i<n;i++) {
		if(arr[i]>max) {
			secondmax=max;
			max=arr[i];
		}
		if(arr[i]>secondmax && arr[i]!=max) {
			secondmax=arr[i];
		}
	}
	System.out.println(max);
	System.out.println(secondmax);
}
}
