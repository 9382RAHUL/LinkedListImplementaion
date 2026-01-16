package com.rahuljava.app.dummy;


public class MyfirstProgram {
	private int a;
	private int b;
	private int c;
public MyfirstProgram(int a, int b, int c) {
		super();
		this.a = a;
		this.b = b;
		this.c = c;
	}
public int getA() {
		return a;
	}
	public void setA(int a) {
		this.a = a;
	}
	public int getB() {
		return b;
	}
	public void setB(int b) {
		this.b = b;
	}
	public int getC() {
		return c;
	}
	public void setC(int c) {
		this.c = c;
	}
public static void main(String[] args) {
MyfirstProgram d=new MyfirstProgram(30, 20, 10);
System.out.println(d.getA());
System.out.println(d.getB());
System.out.println(d.getC());

}
}
