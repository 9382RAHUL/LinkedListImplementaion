package com.rahuljava.app.dummy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ListItem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String>list=new ArrayList<String>(Arrays.asList("Cheery","Fig","Apricot","Butternut","Guava","Kiwi"));
		System.out.println(list);
	    System.out.println(list.contains("Kiwi"));

	    for(int i=0;i<list.size();i++) {
	    	for(int j=0;j<list.size()-1-i;j++) {
	    		if(list.get(j).compareToIgnoreCase(list.get(j+1))>0) {
	    			String temp=list.get(j);
	    			list.set(j, list.get(j+1));
	    			list.set(j+1, temp);
	    		}
	    	}
	    }
	    System.out.println(list);

	}

}
