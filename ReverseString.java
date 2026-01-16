package com.rahuljava.app.dummy;

public class ReverseString {

	public static void main(String[] args) {
		String res = "rahul";
		int a=501;
//		String rev="";
//		for(int i=res.length()-1;i>=0;i--) {
//			rev+=res.charAt(i);
//		}
//		System.out.println(rev);
		int rem=0;
		while(a>0) {
			int digit=a%10;
			rem=rem*10+digit;
			a=a/10;
		}
		System.out.println(rem);
		
		// TODO Auto-generated method stub

	}

}
