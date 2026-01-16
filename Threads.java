package com.rahuljava.app.dummy;
class Mythread extends Thread{
	public void run() {
		System.out.println("thread is running");
	}
}
public class Threads {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mythread t1=new Mythread();
		t1.start();

	}

}
