package com.Arrays;

public class Prime {
	// Online Java Compiler (Editor)
	// Write and run Java online using this editor.

	    public static boolean fin(int n){
	         for(int i=2;i<=Math.sqrt(n);i++){
	            if(n%i==0){
	System.out.println("not");
	                return false;
	            }
	        }
	        return true;
	    }
	    public static void main(String[] args) {
	        System.out.println("Try clicking the Run button.");
	        int n=1;
	        System.out.println(fin(n));
	        
	       
	    }
	}

