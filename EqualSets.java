package com.rahuljava.app.dummy;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class EqualSets {
public static void main(String[] args) {
	Set<Character>c1=new LinkedHashSet<Character>();
	Set<Character>c2=new LinkedHashSet<Character>();
	c1.add('a');
	c1.add('b');
	c1.add('c');
	c2.add('a');
	c2.add('b');
	c2.add('c');
	c2.add('t');
	System.out.println(c1);
	System.out.println(c2);

	if(c1.equals(c2)) {
		System.out.println("they are same");
	}
	else {
		System.out.println("not same");
	}
	
//	  boolean isEqual = true;
//      if (c1.size() != c2.size()) {
//          isEqual = false;
//      } else {
//          for (Character ch : c1) {
//              if (!c2.contains(ch)) {
//                  isEqual = false;
//                  break;
//              }
//          }
//      }
//
//      System.out.println(isEqual ? "Sets are same" : "Sets are different");
	
}
}
