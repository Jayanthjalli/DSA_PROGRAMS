package com.Arrays;

import java.util.HashMap;
import java.util.Map;

public class FrequencyCount {

	public static void main(String[] args) {
		System.out.println("hai");
		int a[]= {10,20,30,50,30,20};
		HashMap<Integer, Integer> s=new HashMap<Integer, Integer>();
		
		for(int i=0;i<a.length;i++) {
			if(s.containsKey(a[i])) {
				s.put(a[i], s.get(a[i]) + 1);
			}else {
				s.put(a[i], 1);
			}
		}
		
		for(Map.Entry<Integer, Integer> e:s.entrySet()) {
			System.out.println(e.getKey()+"---- "+e.getValue());
		}
	}
}
