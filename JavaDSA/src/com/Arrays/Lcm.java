package com.Arrays;

public class Lcm {
	
	static int s(int a,int b) {
		while(b!=0) {
			int rem=a%b;
			a=b;
			b=rem;
		}
		return  a;
	}
	static long s1(int a,int b,int gcd) {
		
		
		
		return (long) a/(gcd)*b;
	}
	
	
public static void main(String[] args) {
	int a=4;
	int b=6;
int gcd=s(a,b);
	System.out.println(s1(a,b,gcd));
}
}
