package com.rahuljava.app.dummy;
abstract class AbsImp{
	abstract void demo();
}
class Childabs extends AbsImp{
	public void demo() {
		System.out.println("hello");
	}
}
public class Abstract {
public static void main(String[] args) {
	Childabs a=new Childabs();
	a.demo();
}
}
