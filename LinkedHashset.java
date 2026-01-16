package com.rahuljava.app.dummy;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashset {
public static void main(String[] args) {
	String str="methodoverloading";
	Set<Character> s1=new LinkedHashSet<>();
	for(char ch:str.toCharArray()) {
		s1.add(ch);
	}
	System.out.println(s1);
}
}
