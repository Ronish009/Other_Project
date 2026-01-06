package com.ron.inetpsa.default1;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;
import java.util.TreeSet;

public class Map21 {
     
	public static void Check(Integer i) {
		System.out.println("check1");
	}
	public static void Check(long i) {
		System.out.println("check2");
	}
	public static void main(String[] args) {
     Map21 m = new Map21();
     m.Check(1);
     TreeSet<StringBuffer> t = new TreeSet<>();
     t.add(new StringBuffer("a"));
     t.add(new StringBuffer("b"));
     System.out.println(t);
     StringBuffer a = new StringBuffer("a");
     StringBuffer b = new StringBuffer("a");
     System.out.println(a==b);
     System.out.println(a.equals(b));
     
	}
}
