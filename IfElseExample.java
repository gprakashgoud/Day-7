package com.codegnan.controlstatements;

import java.util.Scanner;

public class IfElseExample {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		double accountBalance = 50000.0;
		System.out.println("Enter withdraw amount: ");
		double withdrawAmount= scanner.nextDouble();
		if(withdrawAmount<=accountBalance) {
		accountBalance-=withdrawAmount;
		System.out.println("withdrawAmount: "+withdrawAmount+
				"successfully.. availablebalance is : "+accountBalance);
	}else {
		System.out.println("Insufficient Funds");
	}
    scanner.close();
	}
}
