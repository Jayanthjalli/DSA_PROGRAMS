package com.Arrays;

public class ColorSort {
public static void main(String[] args) {
	int num[]= {2,0,2,1,1,0};
	int count=0;
	int count1=0;
	int count2=0;
	for(int i=0;i<num.length;i++) {
		if(num[i]==0) {
			count++;
		}else if(num[i]==1) {
			count1++;
		}else {
			count2++;

		}
	}
	
	int r=0;
	while(count>0) {
		num[r]=0;
		r++;
		count--;
	}
	while(count1>0) {
		num[r]=1;
		r++;
		count1--;
	}
	
	while(count2>0) {
		num[r]=2;
		r++;
		count2--;
	}
	
	for(int n:num) {
	System.out.print(n+" ");}
	
	
//dutch national flag algorithms
helo(num);
		System.out.println("^^^^^^^^^^^^");
		for(int n1:num) {
			System.out.print(n1+" ");}
	}
	
	

static void helo(int num[])
{
	
	int I=0;
	int J=1;
	int K=2;
	while(J<=K) {
		if(num[J]==1) {
			J++;
		}
		
		else if(num[J]==2) {
			swap(num,J,K);
			K--;
		}else {
			//num[J]==0
			swap(num,J,I);
			J++;
				I++;
			
			
		}}}
static void swap(int num[],int j,int k) {
	int temp=num[j];
	num[j]=num[k];
	num[k]=temp;
}
}



