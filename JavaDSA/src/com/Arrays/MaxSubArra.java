package com.Arrays;

public class MaxSubArra {

	
	public static void main(String[] args) {
		int nums[]= {-2,1,-3,4,-1,2,1,-5,4};
		int max=Integer.MIN_VALUE;
		for(int i=0;i<nums.length;i++) {
			int sum=0;
			for(int j=i;j<nums.length;j++) {
				sum=sum+nums[j];
				if(sum>max) {
					max=sum;
				}
			}
		}
		System.out.println(max);
		
		
		//kadanes ALGORITHms
		int curent=nums[0];
		int overall=nums[0];
		for(int i=1;i<nums.length;i++) {
		    if (curent + nums[i] > nums[i]) {
				curent+=nums[i];
			}else {
				curent=nums[i];
				
			}
			if(curent>overall) {
				overall=curent;
			}
		}
		System.out.println(overall);//drawback is the time exceeds limit
		
		//to print the tracking subarray

int curent1 = nums[0];

int overall1 = nums[0];

int start = 0;
int end = 0;
int tempStart = 0;

for (int i = 1; i < nums.length; i++) {

    if (curent1 + nums[i] > nums[i]) {
        curent1 += nums[i];
    } else {
        curent1 = nums[i];

        tempStart = i;
    }

    if (curent1 > overall1) {
        overall1 = curent1;

        start = tempStart;
        end = i;
    }
}

System.out.println("Maximum Sum: " + overall1);

System.out.println("Maximum Subarray:");

for (int i = start; i <= end; i++) {
    System.out.print(nums[i] + " ");
}

	}
}
