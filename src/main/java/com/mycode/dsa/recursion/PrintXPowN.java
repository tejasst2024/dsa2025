package com.mycode.dsa.recursion;

public class PrintXPowN {
    public static void main(String[] args) {
        System.out.println(pow(2, 6));
    }
    public static Integer pow(Integer x, Integer n) {
        if(n == 0) {
            return 1;
        }
        Integer powM1 = pow(x, n - 1);
        Integer pow = x * powM1;
        return pow;
    }
}
