package com.rahuljava.app.dummy;
class Method{
	public void showa() {
		System.out.println("hell rahul");
	}
}
class Childmethod extends Method{
	@Override
	public void showa() {
		System.out.println("everything is good");
	}
}
public class Methodoverriding {
public static void main(String[] args) {
	Childmethod c=new Childmethod();
	c.showa();
}
}
