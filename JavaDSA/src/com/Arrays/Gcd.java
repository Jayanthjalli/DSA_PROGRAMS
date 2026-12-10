package com.Arrays;

public class Gcd {
	static int s(int limit,int a,int b) {
		
		
		for(int i=limit;i>=1;i--) {
			if(a%i==0 && b%i==0) {
				return i;
			}
		}
		return 1;          //0(min(a,b)
	}
	
	static int s1(int a,int b) {
		while(b!=0) {
			int rem=a%b;
			a=b;
			b=rem;
			
		}
		return a; //0(log(a,b)
	}
public static void main(String[] args) {
	int a=4;
	int b=6;
	int limit=Math.min(a, b);
	System.out.println(s(limit,a,b));
	System.out.println(s1(a,b));

}
}
