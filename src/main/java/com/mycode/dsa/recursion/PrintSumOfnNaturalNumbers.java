package com.mycode.dsa.recursion;

public class PrintSumOfnNaturalNumbers {
    public static void main(String[] args) {
        System.out.println(add(10, 0));
    }

    public static Integer add(Integer n, Integer sum) {
        if(n == 1) {
            return sum + 1;
        } else {
            sum = sum + n;
        }
        return  add(n - 1, sum);
    }
}
