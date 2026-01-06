package com.ron.inetpsa.stream;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

class Emp{
	String name;
	String name1;

	public String getName1() {
		return name1;
	}

	public void setName1(String name1) {
		this.name1 = name1;
	}

	public Emp() {

	}

	public Emp(String name, String name1) {
		super();
		this.name = name;
		this.name1 = name1;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
}
public class Test {
	public static void main(String[] args) {
	Emp e = null;
	System.out.println("a");
	Emp e1 = new Emp(null, null);
    Predicate<Emp> p = t -> t.getName()==null && t.getName1()==null;
    System.out.println(p.test(e1));
    if(p.test(e1)) {
    	System.out.println();
    }
    System.out.println();
    String a=null;
    System.out.println(a.isEmpty());
    	
    }
	}


