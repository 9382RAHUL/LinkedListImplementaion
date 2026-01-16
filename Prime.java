package com.rahuljava.app.dummy;

public class Prime {
	public static boolean isprime(int n) {
		if(n<=1) {
			return false;
		}
		for(int i=2;i<=Math.sqrt(n);i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}
public static void main(String[] args) {
	int n=20;
	if(isprime(n)) {
		System.out.println("prime");
	}
	else {
		System.out.println("not");
	}
}
}
