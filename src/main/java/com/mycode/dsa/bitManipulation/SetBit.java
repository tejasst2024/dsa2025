package com.mycode.dsa.bitManipulation;

public class SetBit {
    public static void main(String[] args) {
        // Set 2nd bit of 0101 to 1
        int val = 5;
        // 2nd bit = position 1
        // Bit Masking 1 << i
        // 1 << 1 = 0001 << 1
        // 0010 = 2
        // 0010 | 0101
        // 0111
        int pos = 1;
        int bitMask = 1 << pos;
        int newNum = bitMask | val;
        System.out.println(newNum);
        // When the o/p is non-zero : bit is 1, zero: bit is 0
        // Update i with position of the bit you wanted to find
    }
}
