package com.demo;

import java.util.Scanner;

public class PalindromeNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num= sc.nextInt();
		int original = num;
		int rev = 0;
		int d;
		
		while(num!=0) {
			d = num%10;
			rev=rev*10+d;
			num = num/10;
		}
		if(rev==original) {
			System.out.println("The number is a palindrome: "+original);
		}
		else {
			System.out.println("the number is not palindrome:"+original);
		}
	}

}
