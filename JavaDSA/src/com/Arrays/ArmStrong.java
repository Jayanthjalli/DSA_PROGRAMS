//
//package com.Arrays;
//
//public class ArmStrong {
//
//    static boolean super1(int s) {
//
//        int digit = s;
//        int count = 0;
//
//        // Count the number of digits
//        if (s == 0) {
//            count = 1;
//        }
//
//        int temp = s;
//
//        while (temp != 0) {
//            count++;
//            temp = temp / 10;
//        }
//
//        // Preserve original number
//        int t = s;
//        int sum = 0;
//
//        // Calculate Armstrong sum
//        while (t != 0) {
//
//            int r = t % 10;
//
//            int power = 1;
//
//            for (int i = 1; i <= count; i++) {
//                power = power * r;
//            }
//
//            sum = sum + power;
//
//            t = t / 10;
//        }
//
//        return sum == digit;
//    }
//
//    public static void main(String[] args) {
//
//        int s = 103;
//
//        System.out.println(super1(s));
//    }
//}



package com.Arrays;

public class ArmStrong {

    static boolean super1(int s) {

    	String s1=String.valueOf(s);
    	int n=s1.length();
    	long so=0;
    	for(int i=0;i<n;i++) {
    		int dd=s1.charAt(i)-'0';
    		so+=(long) Math.pow(dd,n);
    	}

        return s == so;
    }

    public static void main(String[] args) {

        int s = 103;

        System.out.println(super1(s));
    }
}
