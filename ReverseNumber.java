package com.demo;

import java.util.Scanner;

public class ReverseNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int rev = 0;
		int d;
		while(num!=0) {
			d = num%10;
			rev = rev*10+d;
			num = num/10;
			
		}
		System.out.println("The reverse of the number is:"+rev);
		
	}

}
