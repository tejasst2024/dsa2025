package com.mycode.dsa.sort;

import java.util.Arrays;
import java.util.List;

public class BubbleSort {
    public static void main(String[] args) {
        List<Integer> li = Arrays.asList(7,8,3,1,2);

        for(int i = 0; i < li.size() - 1; i++) {
            for(int index = 0; index < li.size() - i - 1; index++) {
                if (li.get(index) > li.get(index + 1)) {
                    swap(li, index + 1, index);
                }
            }
        }
        System.out.println(li);
    }

    public static void swap(List<Integer> li, Integer index1, Integer index2) {
        Integer tempVal = li.get(index1);
        li.set(index1, li.get(index2));
        li.set(index2, tempVal);
    }
}
