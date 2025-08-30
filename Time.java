package com.codegnan.controlstatements;

import java.util.Scanner;

public class Time {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the time(in 24hrs format)");
		int time = scanner.nextInt();
		if(time>=5&time<12) {
			System.out.println("Good Morning :");
		}else {
			if(time>=12&time<17) {
				System.out.println("Good Afternoon :");
			}else {
				if(time>=17&time<=22)
				{
					System.out.println("Good Evening : ");
				}else
				 {
					System.out.println("Good Night : ");
				}
			}
		}
	}

}
