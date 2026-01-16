package com.rahuljava.app.dummy;

public class SkipCharacter {
	public static void skip(String ans, String unprocess) {
		if(unprocess.isEmpty()) {
			System.out.println(ans);
			return;
		}
		
		char ch=unprocess.charAt(0);
		if(ch=='a') {
			skip(ans,unprocess.substring(1));
		}
		else {
			skip(ans+ch,unprocess.substring(1));
		}
	}
public static void main(String[] args) {
	skip("","abcdea");
}
}
