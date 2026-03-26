package org.example;

import java.util.*;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LinearSearch {
    public static void main(String[] args){
        int[] arr1={2,3,5,5,5,4};
        int[] arr2={1,6,6,3,9,8,8};

        Map<Integer, Long> freqMap=
                Stream.concat(Arrays.stream(arr1).boxed(),
                        Arrays.stream(arr2).boxed())
                        .collect(Collectors.groupingBy(Function.identity(),
                                Collectors.counting()));

        List<Integer> uniqueNum=
                freqMap.entrySet().stream()
                        .filter(entry -> entry.getValue() == 1)
                        .map(Map.Entry::getKey)
                        .collect(Collectors.toList());

        System.out.println(uniqueNum);

    }

}

