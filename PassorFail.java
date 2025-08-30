package com.codegnan.controlstatements;

import java.util.Scanner;

public class PassorFail {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the marks : ");
		int marks = scanner.nextInt();
		if(marks>=60) {
			System.out.println("pass");
		}else {
			System.out.println("Fail");
		}

	}

}
