package com.Arrays;

public class PerfectNo {
	static int perfectbo(int s1){
		
		int s=0;
		for(int i=1;i<28;i++) {
			if(s1%i==0)
				s+=i;
			
		}
		return s;
	}
	//new  pateern 
	static boolean PerfectNo(int rt){
		if(rt<0) {
			return false;
			
		}
		int sum=1;
		
		for(int i=2;i*i<=rt;i++) {
			
		
		if(rt%i==0) {
			sum+=i;
			if(i!=(rt/i)) {
				sum+=(rt/i);
			}
		}
		}
		
		
		return sum==rt;
	}
public static void main(String[] args) {
	
	int s1=28;
	int u=perfectbo(s1);
	if(s1==u) {
		System.out.println("perfect");
	}else {
		System.out.println("not");
	}
	int rt=28;
	System.out.println(PerfectNo(rt));
	
}
}
