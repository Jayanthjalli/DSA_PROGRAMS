package com.Arrays;

import java.util.Arrays;

public class ProductOfArray {

	
	public static void main(String[] args) {
		int nums[]= {1,2,3,4};
		int n=nums.length;
		int left[]=new int[n];
		int right[]=new int[n];
		int result[]=new int[n];
		
		left[0]=1;
		for(int i=1;i<n;i++) {
			left[i]=left[i-1]*nums[i-1];
		}
		System.out.println(Arrays.toString(left));

		right[n-1]=1;
		for(int j=n-2;j>=0;j--) {
			right[j]=right[j+1]*nums[j+1];
		}
		System.out.println(Arrays.toString(right));

		for(int k=0;k<n;k++) {
			result[k]=left[k]*right[k];
		}
System.out.println(Arrays.toString(result));
	}
}
