package com.demo;

import java.util.Scanner;

public class CountDigitNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int d;

		int count = 0;
		while(num!=0) {
			d = num%10;
			count++;
			num = num/10;
		}
		System.out.println(" the number of count is :"+count);
	}

}
