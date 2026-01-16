package com.rahuljava.app.dummy;

public class Reversewords {

public static void main(String[] args) {
	String s1="hello rahul";
	String []s2=s1.split(" ");
	String res="";
	for(String ch:s2) {
	String ans=reverse(ch);
		res+=ans+" ";
	}
	System.out.println(res);
}
public static String reverse(String s) {
	int n=s.length();
	String rev="";
	for(int i=s.length()-1;i>=0;i--) {
		rev+=s.charAt(i);
	}
	return rev;
}

}
