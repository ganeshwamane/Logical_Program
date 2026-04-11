package com.demo;

import java.util.Scanner;

public class StrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int original = num;
        int sum = 0;

        while (num != 0) {
            int d = num % 10;

            int fact = 1;
            for (int i = 1; i <= d; i++) {
                fact = fact * i;
            }

            sum = sum + fact;
            num = num / 10;
        }

        if (sum == original) {
            System.out.println("The number is a Strong number: " + original);
        } else {
            System.out.println("The number is NOT a Strong number: " + original);
        }

        sc.close();
    }
}