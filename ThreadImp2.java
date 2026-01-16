package com.rahuljava.app.dummy;

public class ThreadImp2 implements Runnable{
	public void run() {
		System.out.println("thread");
	}
public static void main(String[] args) {
	ThreadImp2 t2=new ThreadImp2();
	Thread t=new Thread(t2);
	t.start();
}
}
