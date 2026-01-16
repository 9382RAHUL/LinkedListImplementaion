package com.rahuljava.app.dummy;

import java.util.LinkedHashSet;
import java.util.Set;

public class FirstRepeating {
public static void main(String[] args) {
	int []arr= {4,5,1,4,2,5,3,1,};
	
	Set<Integer>st=new LinkedHashSet<Integer>();
	int res=-1;
	for(int ch:arr) {
		if(st.contains(ch)) {
			res=ch;
			break;
		}
		st.add(ch);
	}
	System.out.println(res);
}
}
