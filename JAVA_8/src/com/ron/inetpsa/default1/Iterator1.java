package com.ron.inetpsa.default1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Iterator1 {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>();
		list.add(12);
		list.add(13);
		list.add(14);
		Consumer<Integer> consumer = a->System.out.println(a*a);
		Iterator<Integer> iterator = list.iterator();
		iterator.forEachRemaining(consumer);
		System.out.println("=====================================");
		List<Integer> list2 =Arrays.asList(1,3,5,7,9,3,6);
		IntPredicate a= value -> value%2!=0;
		IntStream.range(0, list2.size()).filter(a).mapToObj(i->list2.get(i)).forEach(System.out::println);
	    System.out.println("========================================");
	    List<String> list4 = Arrays.asList("Ronish","Rachit","Salman","Radhe");
	    IntStream.range(0, list4.size()).mapToObj(i->i+":"+list4.get(i)).collect(Collectors.toList()).forEach(System.out::println);
	    System.out.println("========================================");
	    HashMap<Integer, String> map1 = list4.stream().collect(HashMap<Integer, String>::new, (map2,value)->map2.put(map2.size(),value), (map3, map4)->{});
	    map1.forEach((k,v)->System.out.println(k+":"+v));
	    System.out.println("========================================");
	    List<String> vowels = List.of("a", "e", "i", "o", "u");
	    StringBuilder result = vowels.stream().collect(StringBuilder::new, (x, y) -> x.append(y),
	 		(a1, b) -> a1.append(",").append(b));
	   System.out.println(result.toString());
	   Map<Integer, String> map3 = new HashMap<>();
	   map3.put(1, "ronish");
	   map3.put(100, "rachit");
	   Comparator<Map.Entry<Integer, String>> c = (a5,b5)->a5.getKey()>b5.getKey()?-1:a5.getKey()<b5.getKey()?1:0;
	   map3.entrySet().stream().sorted(c).map(a7->a7.getKey()).forEach(System.out::println);
	   System.out.println("================================");
	   new ArrayList<Integer>(map3.keySet()).forEach(System.out::println);
	   
	}
}
