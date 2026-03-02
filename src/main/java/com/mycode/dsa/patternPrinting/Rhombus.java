package com.mycode.dsa.patternPrinting;

import java.util.Scanner;

public class Rhombus {
    public static void main(String[] args) {
        int input = 5;
        for (int i = 0; i < input; i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(" ".repeat(input - i - 1)).append("*".repeat(input));
            System.out.println(sb.toString());
        }
    }
}
