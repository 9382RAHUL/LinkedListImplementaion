package com.rahuljava.app.dummy;

import java.util.HashMap;

public class Uniquele {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []arr= {10,12,45,33,33,56,89};
		HashMap<Integer, Integer>map=new HashMap<>();
		
		for(int i=0;i<arr.length;i++) {
			int num=arr[i];
			if(map.containsKey(num)) {
				map.put(num,map.get(num)+1);
			}
			else {
				map.put(num,1);
			}
		}
		for(int ans:map.keySet()) {
			if(map.get(ans)==1) {
				System.out.println(ans);
			}
		}
		
	}

}
