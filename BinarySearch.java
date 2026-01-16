package com.rahuljava.app.dummy;

public class BinarySearch {
	public static int binarysearch(int []arr, int key) {
		int l=0;
		int e=arr.length-1;
		while(l<=e) {
			int mid=l+(e-l)/2;
			if(arr[mid]==key) {
				return mid;
			}
			else if(arr[mid]<key) {
				l=mid+1;
			}
			else {
				e=mid-1;
			}
		}
		return -1;
	}
public static void main(String[] args) {
	int []arr= {1,2,4,6,8,98,100,8988,9000};
	System.out.println("the output us "+ binarysearch(arr, 4));
}
}
