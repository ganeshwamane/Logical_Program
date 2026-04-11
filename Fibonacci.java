package com.demo;

import java.util.Scanner;

public class Fibonacci {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int num = sc.nextInt();

		int a = 0, b = 1;

		System.out.print("Fibonacci Series:");

		for (int i = 1; i <= num; i++) {
			System.out.print(a + " ");

			int next = a + b;
			a = b;
			b = next;
		}

	}
}