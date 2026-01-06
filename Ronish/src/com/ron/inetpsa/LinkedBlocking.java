package com.ron.inetpsa;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;

public class LinkedBlocking {
	public static void main(String[] args) {
		LinkedBlockingQueue<Integer> list = new LinkedBlockingQueue<Integer>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(4);
		System.out.println(list);
		Set<Integer> set = new HashSet<Integer>();
		list.drainTo(set, 5);
		System.out.println(set);
		System.out.println(list);

	}

}
