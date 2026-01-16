package com.rahuljava.app.dummy;

import java.util.LinkedList;

class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	  }	
}
public class LinkedListImp {
	Node head;
	public  void inserthead(int data) { 
		Node newnode=new Node(data);
		
			newnode.next=head;
			head=newnode;
		}
	public void insertend(int data) {
		Node newnode=new Node(data);
		if(head==null) {
			newnode.next=head;
			return;
		}
		Node temp=head;
		while(temp.next!=null) {
			temp=temp.next;
		}
		temp.next=newnode;
	}
	
	public void printdata() {
		Node temp=head;
		while(temp!=null) {
			System.out.print(temp.data+"->");
			temp=temp.next;
		}
		System.out.println("null");
	}
//	public void delete(int key) {
//		Node temp=head;
//		Node prev=null;
//		if(temp.data==key && temp!=null) {
//			head=temp.next;
//		}
//		while(temp!=null && temp.data!=key) {
//			prev=temp;
//			temp=temp.next;
//			
//		}
//		if(temp==null) {
//			return;
//		}
//		prev.next=temp.next;
//
//				
//	}
	public void delete(int key) {
		Node temp=head;
		Node prev=null;
		if(temp.data==key && temp!=null) {
			head=temp.next;
		}
		while(temp!=null && temp.data!=key) {
			prev=temp;
			temp=temp.next;
			
		}
		if(temp==null) {
			return;
		}
		prev.next=temp.next;
	}
	public Node reverse() {
		Node prev=null;
		Node curr=head;
		Node next=null;
		while(curr!=null) {
			next=curr.next;
			curr.next=prev;
			prev=curr;
			curr=next;
		}
		return prev;
	}

public static void main(String[] args) {
	LinkedListImp list=new LinkedListImp();
	list.inserthead(10);
	list.inserthead(20);
//	list.print();
	list.insertend(30);
	list.insertend(40);
	list.insertend(50);
	list.insertend(60);
	list.insertend(70);
	list.insertend(80);
	
	list.printdata();
	System.out.println("................");
	list.delete(40);
	System.out.println("deleted");
	list.printdata();
//	
	
list.head=list.reverse();
	list.printdata();
	
	
}
}
