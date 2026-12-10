package com.Arrays.HashMap_PrefixSum;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SubArraySumToK {
	
	static void printArr(int arr[],int start,int end) {
		System.out.print("{");
		for(int i=start;i<=end;i++) {
			System.out.print(arr[i]);
			if(i<end) {
				System.out.print(", ");
			}
		}
		System.out.print("}");
		
		

	}
	static void subArr(int arr[],int target) {
		Map<Integer,List<Integer>> ma=new HashMap<>();
		ma.put(0, new ArrayList<>());
		ma.get(0).add(-1);
		int prefixSum=0;
		for(int i=0;i<arr.length;i++) {
			prefixSum+=arr[i];
			if(ma.containsKey(prefixSum-target)) {
				for(int st:ma.get(prefixSum)) {
				printArr(arr,st+1,i);
				}
				
			}else {
				ma.put(prefixSum, new ArrayList<>());
				ma.get(prefixSum).add(i);
				
			}
			
			
		}	
	}
public static void main(String[] args) {
	int arr[]= {3,4,-7,1,3,3};
	int target=0;
	subArr(arr,target);
}
}
