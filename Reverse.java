package com.rahuljava.app.dummy;

public class Reverse {
public static void main(String[] args) {
	int n=348;
	int p=0;
	while(n>0) {
		int digit=n%10;
		p=p*10+digit;
		n/=10;
	}
	System.out.println(p);
}
}
