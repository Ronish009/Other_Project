package com.ron.inetpsa.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class HasMap1 {
public static void main(String...args) {
	String a = "s=1,s=2";
    Consumer<String[]> c = t -> {
    	
    };
    List<String> l = new ArrayList<>();
    l.add("s=1");
    l.add("s=2");
	Map<String, String> hm = new HashMap<>();
	Arrays.stream(a.split(",")).map(s->s.split("=")).distinct();
	
}
}
