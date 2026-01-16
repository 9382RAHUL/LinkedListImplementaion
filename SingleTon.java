package com.rahuljava.app.dummy;
class Single{
	private static Single s;
	private Single() {
		
	}
	public static Single getS() {
		if(s==null) {
			s=new Single();
		}
		
		return s;
		
		
	}
	
}
public class SingleTon {
public static void main(String[] args) {
	System.out.println("the ans is "+ Single.getS());
}
}
