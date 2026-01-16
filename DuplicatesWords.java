package com.rahuljava.app.dummy;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicatesWords {
public static void main(String[] args) {
	String s="this is the test and this is only test";
	String[] st1=s.split(" ");
	HashMap<String, Integer>st=new HashMap<String, Integer>();
	
	for(int i=0;i<st1.length;i++) {
		String s1=st1[i];
		if(st.containsKey(s1)) {
			st.put(s1, st.get(s1)+1);
		}
		else {
			st.put(s1, 1);
		}
	}
	for(String ch:st.keySet()) {
		if(st.get(ch)>1) {
			System.out.println(ch);
		}
	}

}
}
