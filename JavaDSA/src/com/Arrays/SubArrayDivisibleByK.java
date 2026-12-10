
package com.Arrays;

import java.util.HashMap;
import java.util.Map;

public class SubArrayDivisibleByK {

    static int sub(int arr[], int k) {

        Map<Integer, Integer> h = new HashMap<>();

        int sum = 0;
        int count = 0;

        h.put(0, 1);

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            int rem = sum % k;

            // Handle negative remainder
            if (rem < 0) {
                rem += k;
            }

            if (h.containsKey(rem)) {
                count += h.get(rem);
            }

            h.put(rem, h.getOrDefault(rem, 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {

        int arr[] = {4, 5, 0, -2, -3, 1};
        int k = 5;

        System.out.println("Count of Subarrays: " + sub(arr, k));
    }
}
