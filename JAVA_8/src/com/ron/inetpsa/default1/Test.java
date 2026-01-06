package com.ron.inetpsa.default1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

class Emp{
	int id;
	String name;
	int rollno;
	public Emp(int id, String name, int rollno) {
		super();
		this.id = id;
		this.name = name;
		this.rollno = rollno;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Emp other = (Emp) obj;
		return id == other.id && Objects.equals(name, other.name);
	}
	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", rollno=" + rollno + "]";
	}
	
}
public class Test {
public static void main(String...ronish) {
 List<Emp> list = Arrays.asList(new Emp(1, "ronish", 1), new Emp(1, "ronish1", 2),new Emp(2, "ravi",4),new Emp(3, "vikas",5));
 Map<Integer, String> map = list.stream().collect(Collectors.toMap(Emp::getId, Emp::getName,(a,b)->{
System.out.println("Duplicate Key");
return a;
 }));
 List<Emp> list1 = new ArrayList<>();
 list1 = list.stream().sorted(Comparator.comparingInt(Emp::getId).reversed()).toList();

 
 System.out.println(map);
 System.out.println("=======================");
 System.out.println(list1);
 Collections.unmodifiableList(list1);
 list1.add(new Emp(6, "dfds", 5));
 System.out.println("Unmodify list");
 System.out.println(list1);
 System.out.println("======================");
 list = list.stream().distinct().collect(Collectors.toList());
 list.forEach(System.out::println);
 
 
 
 
}
}
