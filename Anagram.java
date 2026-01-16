package com.rahuljava.app.dummy;

import java.util.Arrays;
import java.util.Collections;

public class Anagram {
public static void main(String[] args) {
	String s1="rahul";
	String s2="luharr";
	char []s3=s1.toCharArray();
	char []s4=s2.toCharArray();
	if(s1.length()!=s2.length()) {
		System.out.println("not anagram");
		return;
	}
	Arrays.sort(s3);
	Arrays.sort(s4);
	
	for (int i = 0; i < s4.length; i++) {
		if(s3[i]!=s4[i]) {
			System.out.println("not anagram");
			return;
		}
	}
	System.out.println(" anagram");
	
	
	
}
}
