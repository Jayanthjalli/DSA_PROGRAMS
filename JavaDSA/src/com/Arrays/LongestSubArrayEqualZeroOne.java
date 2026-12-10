package com.Arrays;

//LongestSubarrEqual0sand1s 


import java.util.HashMap;
import java.util.Map;

public class LongestSubArrayEqualZeroOne {

    static int sub(int arr[]) {

        Map<Integer, Integer> h = new HashMap<>();

        int sum = 0;
        int max = 0;

        h.put(0, -1);

        for (int i = 0; i < arr.length; i++) {

            // Replace 0 with -1
            if (arr[i] == 0) {
                sum += -1;
            } else {
                sum += 1;
            }

            if (h.containsKey(sum)) {

                int len = i - h.get(sum);

                max = Math.max(max, len);
            } 
            else {
                h.put(sum, i);
            }
        }

        return max;
    }

    public static void main(String[] args) {

        int arr[] = {0, 1, 0, 1, 1, 1, 0};

        System.out.println("Longest Subarray Length: " + sub(arr));
    }
}


