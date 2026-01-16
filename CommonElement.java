package com.rahuljava.app.dummy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class CommonElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String>s1=new ArrayList<String>(Arrays.asList("rahul", "apple", "modak"));
		List<String>s2=new ArrayList<String>(Arrays.asList("rahul", "guava", "modak"));
		Set<String>s=new HashSet<String>();
		
		for(String ans:s1) {
			if(s2.contains(ans)) {
				s.add(ans);
			}
		}
		System.out.println(s);
	}

}
