package com.rahuljava.app.dummy;

import java.util.HashSet;
import java.util.Set;

public class CommonCharacter {
public static void main(String[] args) {
	String s1="apple";
	String s2="grape";
	
	   Set<Character> common = new HashSet<>();

       for (char ch : s1.toCharArray()) {
           
           if (s2.indexOf(ch) != -1) {
               common.add(ch);
           }
       }

       System.out.println("Common characters: " + common);
		
}
}
