package com.mycode.dsa.recursion;

public class PrintFactorial {
    public static void main(String[] args) {
        System.out.println(factorial(5, 1));
    }

    public static Integer factorial(Integer n, Integer fact) {
        if(n == 1) {
            return fact;
        } else {
            fact = fact * n;
        }
        return  factorial(n - 1, fact);
    }
}
