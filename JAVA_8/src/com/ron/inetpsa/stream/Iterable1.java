package com.ron.inetpsa.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.StreamSupport;
import java.lang.Iterable;

class CutomList<T> implements Iterable<T>{
	List<T> list;
	CutomList(List<T> list){
		this.list=list;
	}
	public void add(T s) {
		list.add(s);
	}
	public T getFirst() {
		return list.get(0);
	}
	public T getLast() {
		return list.get(list.size()-1);
	}
	public Iterator<T> iterator(){
		return new SecondIterator();
	}
	
	class SecondIterator<T> implements Iterator<T>{
		private int current=0;
		private int size = list.size();
		
		@Override
		public boolean hasNext() {
			return size-current>=1;
		}
		
		@Override
		public T next() {
			if(!hasNext()) {
				throw new NoSuchElementException();
			}
			T t = (T)list.get(current);
			current+=2;
			return t;
		}
	}
}
public class Iterable1 {
	public static void main(String[] args) {
     List<String> list = Arrays.asList("a","b","c","d","e");
     CutomList<String> cutomList = new CutomList(list);
     for(String c : cutomList) {
    	 System.out.println(c);
     }
     
	}
}
