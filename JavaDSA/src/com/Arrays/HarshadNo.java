package com.Arrays;

public class HarshadNo {
	static int harshadNo(int o) {
		
		int x=o;
		int temp=x;
		int sum=0;
		while(temp>0) {
			sum=sum+(temp%10);
			temp=temp/10;
			
		}
		
		if(x%sum==0) {
return sum;		}
		
		
		return -1;
	}
	
	static int harshadNoString(int o1) {
		String sw=String.valueOf(o1);
		int to=0;
		for(int i=0;i<sw.length();i++) {
			to+=(sw.charAt(i)-'0');
		}
		if(to==o1) {
			return to;
		}
		return -1;
	}
public static void main(String[] args) {
	int o=18;
	int o1=18;

	System.out.println(harshadNo(o));
	System.out.println(harshadNoString(o1));

	
}
}
