package com.rahuljava.app.dummy;

public class Palindrome {
 public static void main(String[] args) {
	String r="abba";
	String rev="";
	for(int i=r.length()-1;i>=0;i--) {
		rev=rev+r.charAt(i);
	}
	System.out.println(rev);
	if(r.equals(rev)) {
		System.out.println("palindrome");
		
	}else {
		System.out.println("not palindrome");
	}
	
}
}
