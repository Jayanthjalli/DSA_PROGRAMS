package com.Arrays.HashMap_PrefixSum.TcsPreviousQuestions;

import java.util.ArrayList;
import java.util.List;

public class DivisorsOfNumbers {
public static void main(String[] args) {
	long n=36;
	List<Long> small=new ArrayList<>();
	List<Long> large=new ArrayList<>();
	for(long i=1;i*i<=n;i++) {
		
		if(n%i==0) {
			small.add(i);
			if(i!=n/i) {
				large.add(n/i);
			}
		}
	}
	for(long k:small) {
		System.out.print(k+" ");

	}
	
	for(long l=large.size()-1;l>=0;l--) {
		System.out.print(large.get((int) l)+" ");

	}
	//   1 2 3 4 6 9 12 18 36 

}
}
