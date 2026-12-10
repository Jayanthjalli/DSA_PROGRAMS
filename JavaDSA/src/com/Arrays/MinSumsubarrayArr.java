
package com.Arrays;

public class MinSumsubarrayArr {

    public static void main(String[] args) {

        int nums[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        // Brute Force Approach

        int min = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {

            int sum = 0;

            for (int j = i; j < nums.length; j++) {

                sum = sum + nums[j];

                if (sum < min) {
                    min = sum;
                }
            }
        }

        System.out.println(min);

        // Kadane's Algorithm

        int curent = nums[0];

        int overall = nums[0];

        for (int i = 1; i < nums.length; i++) {

            if (curent + nums[i] < nums[i]) {
                curent += nums[i];
            } else {
                curent = nums[i];
            }

            if (curent < overall) {
                overall = curent;
            }
        }

        System.out.println(overall);
        
        //to print tarcking subarray
        
int start=0;
int end=0;
int tempatrt=0;
        int curent1 = nums[0];

        int overall1 = nums[0];

        for (int i = 1; i < nums.length; i++) {

        	if (curent1 + nums[i] < nums[i]) {

        	    curent1 += nums[i];

        	} else {

        	    curent1 = nums[i];

        	    tempatrt = i;  // Correct position
        	}

            if (curent1 < overall1) {
                overall1 = curent1;
                
                start=tempatrt;
                end=i;
            }
        }
        System.out.println("Minmum Sum: " + overall1);

        System.out.println("Minmum Subarray:");

        for (int i = start; i <= end; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
