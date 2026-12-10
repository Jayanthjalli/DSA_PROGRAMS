package com.Arrays;

import java.util.HashMap;

public class CountFrequencyOfallNO {
static void count(int nums[]) {
	for(int i=0;i<nums.length;i++) {
		int count=0;
		int h=0;
		for(int j=0;j<nums.length;j++) {
			if(nums[i]==nums[j]) {
				count++;
			}
			
			h=count;
		}
		if(h>count) {
			System.out.println(nums[i]);
		}
	}	
}
public static void main(String[] args) {
		int nums[]= {1,3,4,5,3,2,1,4,5,4,3,2,1,3};
		count(nums);
		HashMap<Integer,Integer> map=new HashMap<>();
		for(int i:nums) {
			map.put(i, map.getOrDefault(i, 0)+1);
		}
		
		System.out.println(map);
		int max=0;
		int ans=-1;
		//highest element from the frequency
		for(int n:map.keySet()) {
			if(map.get(n)>max) {
				max=map.get(n);
				ans=n;
			
			}
		}
		System.out.println("highest : "+ans);
	}
}
