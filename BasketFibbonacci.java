package com.rahuljava.app.dummy;

import java.util.Scanner;

public class BasketFibbonacci {
    
    public static int basket(int n) {
        if (n <= 1) {
            return n;
        } else {
            return basket(n - 1) + basket(n - 2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the basket number (Fibonacci position): ");
        
        int n = sc.nextInt();
        
        System.out.println("Fibonacci result = " + basket(n));
    }
}
