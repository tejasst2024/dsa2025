package com.mycode.dsa.bitManipulation;

public class GetBit {
    public static void main(String[] args) {
        // Get 3rd bit of 1010
        int val = 0b1010;
        // 3rd bit = position 2
        // Bit Masking 1 << i
        System.out.println((1 << 2) & val);
        // When the o/p is non-zero : bit is 1, zero: bit is 0
        // Update i with position of the bit you wanted to find
    }
}
