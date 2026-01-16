package com.rahuljava.app.dummy;

public class ThreadImp1 extends Thread{
	public void run() {
		System.out.println("thread is running");
	}
public static void main(String[] args) {
	ThreadImp1 t=new ThreadImp1();
	t.start();
}
}
