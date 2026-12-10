//package com.Arrays;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class SubArrSumEqualK {
//	static void sub(int i1[],int k) {
//		int n=i1.length;
//		Map<Integer,Integer> h=new HashMap<>();
//		h.put(0,1);
//		int sum=0;
//		int count=0;
//		for(int i=0;i<n;i++) {
//			sum+=i1[i];
//			
//			if(h.containsKey(sum-k)) {
//				count+=h.get(sum-k);
//			}
//			h.put(sum, h.getOrDefault(sum, 0)+1);
//		}
//		
//		System.out.println(count);
//	}
//public static void main(String[] args) {
//	int i[]= {1,2,3};
//	int k=3;
//	sub(i,k);
//	
//	
//}
//}




//subarr with zero sum

package com.Arrays;

import java.util.HashMap;
import java.util.Map;

public class SubArrSumEqualK {
	static boolean sub(int i1[]) {
		int n=i1.length;
		Map<Integer,Integer> h=new HashMap<>();
		h.put(0,1);
		int sum=0;
		int count=0;
		for(int i=0;i<n;i++) {
			sum+=i1[i];
			
			if(h.containsKey(sum)) {
return true;			}
			h.put(sum, h.getOrDefault(sum, 0)+1);
		}
		return false;
					}

	
public static void main(String[] args) {
	int i[]= {4, 2, -3, 1, 6};
	System.out.println(sub(i));
	
	
}
}

