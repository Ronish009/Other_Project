package com.ron.inetpsa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Test2 {

	public static void main(String[] args) {
	String s1 ="name~peter-add~mumbai-md~v-refNo~";
	Map<String, String> map = Arrays.stream(s1.split("-")).map(s->s.split("~", 2)).collect(Collectors.toMap(s->s[0], s->s.length>1?s[1]:""));
	System.out.println(map);
	Pattern.compile("-").splitAsStream(s1.trim()).forEach(System.out::println);
	String a = "sasad";

	HashMap<Character, Long> hm = new HashMap<>();
	for(char c3:a.toCharArray()) {
		Map<Character, Long> c= hm.containsKey(c3)?hm.put(c3, 4):hm.put(c3, 1);
		long a3= a.chars().filter(c5->c5==c3).count();
		
		System.out.println(a3);
		hm.put(c3, a3);
		
		//a3>0?System.out.println("Hi"):System.out.println("No");;
	}
	System.out.println("============");
	System.out.println(hm);
	}
}
