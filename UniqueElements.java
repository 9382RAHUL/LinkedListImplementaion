package com.rahuljava.app.dummy;

import java.util.HashMap;

public class UniqueElements {
	public static void uniqueintegar(int[]arr) {
		HashMap<Integer, Integer> hs=new HashMap<Integer, Integer>();
		for(int i=0;i<arr.length;i++) {
			if(hs.containsKey(arr[i])) {
				hs.put(arr[i], hs.get(arr[i])+1);
				
			}else {
				hs.put(arr[i], 1);
			}
			
		}
		
		 System.out.println("Unique elements (occur once):");
		    for (int key : hs.keySet()) {
		        if (hs.get(key) == 1) {
		            System.out.println(key);
		        }
		    }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []arr= {1,3,4,1};
		
		uniqueintegar(arr);
		

	}

}


