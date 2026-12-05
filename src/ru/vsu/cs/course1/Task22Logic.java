package ru.vsu.cs.course1;

import java.util.ArrayList;
import java.util.List;

public class Task22Logic {

    public static int countOf(List<Integer> list, int value) {
        int count = 0;
        for (Integer v : list) {
            if (v == value) {
                count++;
            }
        }
        return count;
    }

    public static List<Integer> createNewList(List<Integer> list1, List<Integer> list2) {
        List<Integer> result = new ArrayList<>();
        for (Integer v : list1) {
            int times = countOf(list2, v);
            for (int j = 0; j < times; j++) {
                result.add(v);
            }
        }
        return result;
    }
}