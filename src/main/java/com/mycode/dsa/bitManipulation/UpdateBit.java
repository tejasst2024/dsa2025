package com.mycode.dsa.bitManipulation;

public class UpdateBit {
    public static void main(String[] args) {
        // BitMask : 1 << i
        // Operation : AND with NOT
        int num = 5; // 0101
        int pos = 2; // clear 3rd bit - pos 2
        int bitMask = 1 << pos;
        int notBitMask = ~(bitMask);
        int newNum = notBitMask & num;
        System.out.println(newNum);
    }
}
