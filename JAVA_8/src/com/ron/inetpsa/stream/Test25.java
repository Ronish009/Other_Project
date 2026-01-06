package com.ron.inetpsa.stream;

import java.util.Arrays;
import java.util.stream.Stream;

public class Test25 {
	public static void m1(Integer a) {
		System.out.println("H1");
	}
	public static void m1(long a) {
		System.out.println("Hello");
	}
    public static boolean isNumber(String s) {
    	try {
    	Integer.parseInt(s);
    	}catch (Exception e) {
		    return false;
		}
    	return true;
    	
    }
	public static void main(String[] args) {
		String s = "a,b,c,a";
		String s1 = "1,2,3,4";
		String[] a = s1.split(",");
		Integer[] i;
		Integer[] i1;
		boolean f= Stream.of(a).anyMatch(Test25::isNumber);
		System.out.println(f);
		if(!f) {
			i=new Integer[] {-1};
		}else {
			i=Stream.of(a).mapToInt(Integer::parseInt).boxed().toArray(Integer[]::new);
		}
		System.out.println(Arrays.toString(i)+Arrays.toString(i));
		i1=Stream.of(a).mapToInt(Integer::parseInt).boxed().toArray(Integer[]::new);
		System.out.println(Arrays.toString(i1));
		int a3 =10;
		m1(a3);
        
	}

}
