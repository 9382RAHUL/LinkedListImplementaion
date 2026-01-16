package com.rahuljava.app.dummy;
interface App{
	void demo(int r,int p);
}
public class Interfacewithlambda {
public static void main(String[] args) {
	App a=(x,y)->System.out.println(x+y);
	a.demo(10,20);
}
}
