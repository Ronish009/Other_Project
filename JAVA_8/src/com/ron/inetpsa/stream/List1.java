package com.ron.inetpsa.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class List1 {

	public static void main(String[] args) {
		List<Integer> list1 = Arrays.asList(1,2,3,4,5,6,7);
		List<String> list2 =Arrays.asList("r1","r2","r3","r4","r5");
		IntStream.range(0,list1.size()).filter(i->i%2==0).mapToObj(a->list1.get(a)).collect(Collectors.toList()).forEach(System.out::println);
		IntStream.range(0,list2.size()).filter(i->i%2==0).mapToObj(a->list2.get(a)).collect(Collectors.toList()).forEach(System.out::println);
		System.out.println(list1);
		System.out.println(list2);
		List<Integer> list3 = IntStream.range(0,list1.size()).filter(i->i%2==0).mapToObj(a->list1.get(a)).collect(Collectors.toList());
		System.out.println(list3);
	}
}
