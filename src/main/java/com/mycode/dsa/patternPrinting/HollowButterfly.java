package com.mycode.dsa.patternPrinting;

public class HollowButterfly {
    public static void main(String[] args) {
        int input = 10;
        for (int i = 1; i <= input; i++) {
            StringBuilder sb =  new StringBuilder();
            if ( i == 1 || i == input) {
                sb.append("*").append(" ".repeat(input - 2)).append("*");
            } else {
                int spaces = 0;
                int spacesBtw = 0;
                if (i <= input/2) {
                    spaces = Math.max(i - 2, 0);
                    spacesBtw = Math.max(input - (i*2), 0);
                } else {
                    spaces = Math.max(input - i - 1, 0);
                    spacesBtw = Math.max((i-1)%(input/2) * 2, 0);
                }
                sb.append("*").append(" ".repeat(spaces)).append("*");
                sb.append(" ".repeat(spacesBtw));
                sb.append("*").append(" ".repeat(spaces)).append("*");
            }
            System.out.println(sb.toString());
        }
    }
}
