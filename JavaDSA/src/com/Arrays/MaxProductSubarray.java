package com.Arrays;

public class MaxProductSubarray {

	public static void main(String[] args) {

		int n[]= {4,-2,2,3};
		//o(n^2)
//		int max=Integer.MIN_VALUE;
//		for(int i=0;i<n.length;i++) {
//			int mul=1;
//			for(int j=i;j<n.length;j++) {
//				mul=mul*n[j];
//				max=Math.max(max, mul);
//			}
//		}
		
		//o(n)
		int prefix=1;
		int suffix=1;
		int max=Integer.MIN_VALUE;
		for(int i=0;i<n.length;i++) {
			prefix=prefix*n[i];
			suffix=suffix*n[n.length-i-1];
			max=Math.max(max, Math.max(prefix, suffix));
			
			
			
			
		}
		
		
		
		
		
		
		
		System.out.println(max);
		
		
	}

}
