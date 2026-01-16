package com.rahuljava.app.dummy;
class Animal{
	 int a=10;
}
class Cat{
	int a=20;
}
class Child extends Animal{
	int a=30;
	public void m1() {
		int a=40;
		System.out.println(a);
		System.out.println(this.a);
		System.out.println(super.a);
	}
}

public class Demo {
//	 int a=10;
//	 {
//		int a=20;
//		System.out.println(a);
//	 }
//public static void main(String[] args) {
//	Demo d=new Demo();
//	System.out.println(d.a);
//}
public static void main(String[] args) {
 Child c=new Child();
 c.m1();
}
	
}
