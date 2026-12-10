package com.Arrays.HashMap_PrefixSum.TcsPreviousQuestions;

public class AddTwoFractions {
static long gcd(long n3,long d3) {
	while(d3!=0) {
		
		long temp=d3;
		d3=n3%d3;
		n3=temp;
		
		
		
	}
	
	
	return n3;

}
	public static void main(String[] args) {
long n1=1;
long d1=4;
long n2=1;
long d2=4;
long n3=(n1*d2)+(n2*d1);
long d3=d1*d2;
long g=gcd(Math.abs(n3),Math.abs(d3));
System.out.println((n3/g)+"/"+(d3/g));




//                    1/2



	}

}
