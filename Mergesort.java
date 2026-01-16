package com.rahuljava.app.dummy;

public class Mergesort {
	public static void mergesort(int []arr, int low, int high) {
		int mid=low+(high-low)/2;
		if(low<high) {
			mergesort(arr,low,mid);
			mergesort(arr,mid+1,high);
			merge(arr, low, mid, high);
		}
	}
		public static void merge(int []arr, int low, int mid, int high) {
			int n1=mid-low+1;
			int n2=high-mid;
			int l[]=new int[n1];
			int r[]=new int[n2];
			for(int i=0;i<n1;i++) {
				l[i]=arr[low+i];
			}
			for(int j=0;j<n2;j++) {
				r[j]=arr[mid+j+1];
			}
			int i=0;
			int j=0;
			int k=low;
			while(i<n1 && j<n2) {
				if(l[i]<=r[j]) {
					arr[k]=l[i];
					
					i++;
				}
				else {
					arr[k]=r[j];
					j++;
				
				}
				k++;
			}
			while(i<n1) {
				arr[k]=l[i];
				k++;
				i++;
			}
			while(j<n2) {
				arr[k]=r[j];
				k++;
				j++;
			}
		}
	
public static void main(String[] args) {
	int []arr= {2,1,45,23,34};
	mergesort(arr, 0, arr.length-1);
	for(int i=0;i<arr.length;i++) {
		System.out.println(arr[i]);
	}
}
}
