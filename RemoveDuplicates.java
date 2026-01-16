package com.rahuljava.app.dummy;

import java.util.Set;
import java.util.TreeSet;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []arr= {1,4,2,2,4,6,7,9,7,10,10};
		Set<Integer> s1=new TreeSet<Integer>();
		for(int no:arr) {
			s1.add(no);
		}
		System.out.println(s1);
	}

}
