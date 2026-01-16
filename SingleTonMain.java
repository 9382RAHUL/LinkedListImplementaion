package com.rahuljava.app.dummy;
class Singleton{
	private static Singleton instance;
	private Singleton() {};
	public static Singleton getinstance() {
		if(instance==null) {
			instance=new Singleton();
		}
		return instance;
	}
}
public class SingleTonMain {
public static void main(String[] args) {
	System.out.println(Singleton.getinstance());
	System.out.println(Singleton.getinstance());
	System.out.println(Singleton.getinstance());
}
}
