package com.Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Divisors {
	static ArrayList<Integer> s(int a){
		
		List<Integer> l=new ArrayList<>();
		
		for(int i=1;i<=a;i++) {
			if(a%i==0) {
				l.add(i);
			}
			
			
		}
		
		
		return (ArrayList<Integer>) l;
	}
static ArrayList<Integer> s1(int a){
		
		List<Integer> l=new ArrayList<>();
		
		for(int i=1;i<=a/i;i++) {
			if(a%i==0) {
				l.add(i);
				if(i!=a/i)				l.add(a/i);

			}
			
			
		}
		Collections.sort(l);
		
		return (ArrayList<Integer>) l;
	}
public static void main(String[] args) {
	int a=6;
	System.out.println(s(a));
	System.out.println(s1(a));

}
}
