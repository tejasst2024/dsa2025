package com.mycode.dsa.sort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InsertionSort {
    public static void main(String[] args) {
        List<Integer> li = Arrays.asList(7,8,3,1,2);

        for (int i = 1; i < li.size(); i++) {
            int num = li.get(i);
            int j = i - 1;
            while(j >= 0 && li.get(j) > num) {
                li.set(j+1, li.get(j));
                j--;
            }
            li.set(j+1, num);
        }
        System.out.println(li);
    }
}
