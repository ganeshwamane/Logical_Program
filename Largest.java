package com.demo;

import java.util.Scanner;

public class Largest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num1 = sc.nextInt();
		int num2= sc.nextInt();
		int num3=sc.nextInt();
		if(num1>= num2 && num1>=num3) {
			System.out.println("The num1 is Largest:");
		}
		else if(num2>=num1 && num2>=num3) {
			System.out.println("the num2 is Largest:");
		}
		else {
			System.out.println("the num3 is Largest:");
		}
		
		
	}

}
