package com.ron.inetpsa.stream;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Ronish666 {

public static void main(String...ron) {
	Set<String> s = new HashSet<String>(Arrays.asList("Ronish"));
	String a = "Ronish";
	Map<String, String> map = new HashMap<String, String>();
	Map<String, String> map1 = new HashMap<String, String>();
	map.put("Ronish", "R1");
	map.put("Arghya", "Arghya");
	map1.putAll(map);
	//map1.keySet().retainAll(s);
	//System.out.println("Hi"+map);
	//System.out.println("Hi"+map1);
	//map1.entrySet().removeIf(entry -> !s.contains(entry.getKey()));
	map.entrySet().removeIf(entry -> !entry.getKey().equals(a));
	System.out.println(map);
	System.out.println(map1);
	map1.entrySet().removeIf(entry -> !entry.getKey().equals(a));
	System.out.println(map);
	System.out.println("Hiii"+map1);
 }
}
