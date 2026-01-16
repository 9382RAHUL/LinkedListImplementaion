package com.rahuljava.app.dummy;
interface I1 {
    void demo(String name);
}

class Childreen implements I1 {
    public void demo(String name) {
        System.out.println("Hello Rahul " + name);
    }
}

public class InterfacewithoutLambda {
    public static void main(String[] args) {
        Childreen c=new Childreen();
        c.demo("modak");
    }
}

// TODO Auto-generated method stub
//I1 a=new I1() {
//	public void demo(String name) {
//		System.out.println("hello rahul"+name);
//	}
//};
//a.demo("modak");
