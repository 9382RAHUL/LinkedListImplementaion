package com.rahuljava.app.dummy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Intersection {
public static void main(String[] args) {
	int []f1= {1, 2, 3, 4};
	
	int []f2= {3, 4, 5, 6};
	List<Integer>a1=new ArrayList<Integer>();
	List<Integer>a2=new ArrayList<Integer>();
	for(int num:f1) {
		a1.add(num);
	}
	for(int num:f2) {
		a2.add(num);
	}
	Set<Integer>st=new HashSet<Integer>();
	for(int ch:a1) {
		if(a2.contains(ch)) {
			st.add(ch);
		}
	}
	System.out.println(st);
}
}
