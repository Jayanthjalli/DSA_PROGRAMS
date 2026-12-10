
package com.Arrays;

import java.util.HashMap;
import java.util.Map;

public class CountSubArrayEqualZeroOne {

    static int sub(int arr[]) {

        Map<Integer, Integer> h = new HashMap<>();

        int sum = 0;
        int count = 0;

        h.put(0, 1);

        for (int i = 0; i < arr.length; i++) {

            // Replace 0 with -1
            if (arr[i] == 0) {
                sum += -1;
            } else {
                sum += 1;
            }

            if (h.containsKey(sum)) {
                count += h.get(sum);
            }

            h.put(sum, h.getOrDefault(sum, 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {

        int arr[] = {0, 1, 0, 1};

        System.out.println("Count of Subarrays: " + sub(arr));
    }
}
