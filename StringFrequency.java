package com.rahuljava.app.dummy;

import java.util.HashMap;
import java.util.Map;

public class StringFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="rahulll modaak";
		int maxi=Integer.MIN_VALUE;
		int mini=Integer.MAX_VALUE;
		
		HashMap<Character, Integer> map=new HashMap<Character, Integer>();
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch==' ') {
				continue;
			}
			if(map.containsKey(ch)) {
				map.put(ch, map.get(ch)+1);
			}
			else {
				map.put(ch, 1);
			}
		}
		for(char key:map.keySet()) {
			if(map.get(key)==1) {
				System.out.println(key);
			}
		}
		for(Map.Entry<Character, Integer>entry:map.entrySet()) {
			if(mini>entry.getValue()) {
				mini=entry.getValue();
			}
			if(maxi<entry.getValue()) {
				maxi=entry.getValue();
			}
			
		}
		System.out.println(map);
		System.out.println(mini);
		System.out.println(maxi);
		

	}

}
