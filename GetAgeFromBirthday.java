package com.rahuljava.app.dummy;

import java.time.LocalDate;
import java.time.Period;

public class GetAgeFromBirthday {
public static void main(String[] args) {
	LocalDate birthdate=LocalDate.of(2002, 9, 19);
	LocalDate currectdate=LocalDate.now();
	int age=Period.between(birthdate, currectdate).getYears();
	if(age>=18) {
		System.out.println("i am greater than 18 years old");
	}
	else {
		System.out.println("i am not greater than 18 years old");
	}
	System.out.println("your age is "+ age);
	
}
}
