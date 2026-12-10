package com.Arrays;

public class MovesZeros {
	static void swap(int as[],int i,int j) {
		int temp=as[i];
		as[i]=as[j];
		as[j]=temp;
	}
	static void moves(int as[]) {
		int n=as.length;
		int i=0;
		for(int j=0;j<n;j++) {
			if(as[j]!=0) {
				swap(as,i,j);
				i++;
				
			}
		}
		
		
	}
public static void main(String[] args) {
	int as[]= {0,1,0,3,12};
	moves(as);
	for(int i:as) {
	System.out.print(i+" ");}
}
}
