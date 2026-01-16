package com.rahuljava.app.dummy;

import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicatesWordsRemove {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="rahul vinay rahul modak";
		String []s3=s.split(" ");
//		for(int i=0;i<s3.length;i++) {
//			System.out.println(s3[i]);
//		}

		Set<String>s1=new LinkedHashSet<String>();
		for(String str:s3) {
			s1.add(str);
		}
		System.out.println(s1);
	}

}
