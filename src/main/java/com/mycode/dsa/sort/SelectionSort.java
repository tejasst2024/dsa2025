package com.mycode.dsa.sort;

import java.util.Arrays;
import java.util.List;

public class SelectionSort {
    public static void main(String[] args) {
        List<Integer> li = Arrays.asList(7,8,3,1,2);

        for (int i = 0; i < li.size() - 1; i++) {
            int indexToSwap =  i;
            for (int j = i + 1; j < li.size(); j++) {
                if(li.get(j) < li.get(indexToSwap)) {
                    indexToSwap = j;
                }
            }
            int temp = li.get(i);
            li.set(i, li.get(indexToSwap));
            li.set(indexToSwap, temp);
        }
        System.out.println(li);
    }
}
