package com.Arrays;

public class StrongNo {
	static boolean isStrongNo(int i1) {
		int i11=i1;
		int j=0;
		int temp=0;

		while(i11!=0)
		{
			j=i11%10;
			int re=1;
			
			for(int i=1;i<=j;i++) {
				re*=i;	
			}
			temp+=re;
i11=i11/10;
		}
		
		
		return i1==temp;
	}
public static void main(String[] args) {
	int i=145;
	System.out.println(isStrongNo(i));
}
}
