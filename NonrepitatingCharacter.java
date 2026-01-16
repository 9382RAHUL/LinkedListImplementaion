package com.rahuljava.app.dummy;

import java.util.HashMap;

public class NonrepitatingCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name=" vinaay paul";
		HashMap<Character, Integer>map=new HashMap<Character, Integer>();
		for(int i=0;i<name.length();i++) {
			
			char ch=name.charAt(i);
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
		for(char ch:map.keySet()) {
			if(map.get(ch)==1) {
				System.out.println(ch);
			}
		}
		

	}

}
