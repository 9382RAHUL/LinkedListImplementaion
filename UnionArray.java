package com.rahuljava.app.dummy;

import java.util.HashSet;
import java.util.Set;

public class UnionArray {
public static void main(String[] args) {
	int []a1= {1, 2, 3, 4};
			
	int []a2= {3, 4, 5, 6};
	
	Set<Integer>st=new HashSet<Integer>();
	for(int i=0;i<a1.length;i++) {
		st.add(a1[i]);
	}
	for(int i=0;i<a2.length;i++) {
		st.add(a2[i]);
	}
	System.out.println(st);
	
}
}
