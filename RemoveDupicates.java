package com.rahuljava.app.dummy;

import java.util.Arrays;

public class RemoveDupicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []arr= {1,1,2,90,5,98,7,8,8};
		removeduplicates(arr);

	}
	public static void removeduplicates(int []arr) {
		Arrays.sort(arr);
		int n=arr.length;
		
		int p=1;
		for(int i=1;i<n;i++) {
			if(arr[i]!=arr[i-1]) {
				arr[p]=arr[i];
			p++;
			}
		}
		for(int i=0;i<p;i++) {
			System.out.println(arr[i]);
		}
	}

}
