package com.rahuljava.app.dummy;

import java.util.Set;
import java.util.TreeSet;

public class Panagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1="The Quick brown fox jumps over the lazy dog";
		String s2=s1.replaceAll(" ", "").toLowerCase();
		System.out.println(s2);
		Set<Character>ch1=new TreeSet<Character>();
		for(char ch:s2.toCharArray()) {
			ch1.add(ch);
		}
		if(ch1.size()==26) {
			System.out.println("panagram");
		}
		else {
			System.out.println("not panagram");
		}
	}

}
