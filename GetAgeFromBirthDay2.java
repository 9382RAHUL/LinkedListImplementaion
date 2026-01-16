package com.rahuljava.app.dummy;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class GetAgeFromBirthDay2 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the age");
	String s=sc.nextLine();
	DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd-MM-yyyy");//// Just change the format 
	try {
		LocalDate birthdate=LocalDate.parse(s,formatter);
		LocalDate currentdate=LocalDate.now();
		int age=Period.between(birthdate, currentdate).getYears();
		if(age>=18) {
			System.out.println("i am greater than 18");
		}else {
			System.out.println("i am not greater than 18");
		}
		
		System.out.println("age is "+age);
	} catch (Exception e) {
		System.out.println("invalid data");
	}
	
}
}
