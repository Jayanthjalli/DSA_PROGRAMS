package com.Arrays;

import java.util.Scanner;
//
//public class Palindrome {
//	
//	static boolean rev(int i) {
//		if(i<0) {
//			return false;
//		}
//		int y=i;
//		int n=0;
//		int temp=0;
//		while(i!=0) {
//			n=i%10;
//			temp=temp*10+n;
//			i=i/10;
//		}
//		
//		
//		
//		
//		return temp==y;
//	}
//	
//	
//public static void main(String[] args) {
//	System.out.println("enter the no: ");//o(log(n))
//	Scanner s=new Scanner(System.in);
//		int i	=s.nextInt();
//		
//		
//			System.out.println(		rev(i));
//		
//}
//}



public class Palindrome {
	
	static boolean rev(int j) {
		String g=String.valueOf(j);
		int n=g.length(); // o(log(n)) two pointer
		for(int i=0;i<n/2;i++) {
		if(g.charAt(i)!=g.charAt(n-i-1)) {
			return false;
		}}
		
		
		
		return true;
	}
	
	
public static void main(String[] args) {
	System.out.println("enter the no: ");//o(log(n))
	Scanner s=new Scanner(System.in);
		int i	=s.nextInt();
		
		
			System.out.println(		rev(i));
		
}
}

