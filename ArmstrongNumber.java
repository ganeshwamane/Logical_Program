package com.demo;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int original = num;
        int sum = 0;

        while (num != 0) {
            int d = num % 10;
            sum = sum + (d * d * d); // cube of digit
            num = num / 10;
        }

        if (sum == original) {
            System.out.println("The number is an Armstrong number: " + original);
        } else {
            System.out.println("The number is NOT an Armstrong number: " + original);
        }

        sc.close();
    }
}