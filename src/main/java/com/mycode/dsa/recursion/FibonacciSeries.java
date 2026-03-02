package com.mycode.dsa.recursion;

public class FibonacciSeries {
    public static void main(String[] args) {
        System.out.print(0 + " ");
        System.out.print(1 );
        fibo(0, 1, 10);

    }

    public static void fibo(Integer num1, Integer num2, Integer n) {
        int num3 = num1 + num2;
        System.out.print(" " + num3);
        if(n == 0) {
            return;
        }
        fibo(num2, num3, n - 1);
    }
}
