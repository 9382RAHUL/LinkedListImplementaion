package com.rahuljava.app.dummy;

public class BubbleSort {

public static void main(String[] args) {
	int []arr= {2,34,21,45,67,32};
	for(int i=0;i<arr.length;i++) {
		for(int j=i;j<arr.length-1-i;j++) {
			if(arr[j]>arr[j+1]) {
				int temp=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]=temp;
			}
		}
	}
	for(int i=0;i<arr.length;i++) {
		System.out.println(arr[i]);
	}
}
}
