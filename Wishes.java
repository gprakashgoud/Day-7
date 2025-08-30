package com.codegnan.controlstatements;

import java.util.Scanner;

public class Wishes {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter city name : ");
		String city=scanner.next();
		if(city.equalsIgnoreCase("hyderabad")) {
			System.out.println("Hello Hydarabadi");
		}else {
			if(city.equalsIgnoreCase("banglore")) {
				System.out.println("Hello Kannadiga..");
			}else {
				if(city.equalsIgnoreCase("Chennai")) {
					System.out.println("Hello madrasi..");
				}else {
					System.out.println("please enter valid city name");
				}
			}
		}
		
	}

}
