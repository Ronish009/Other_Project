package com.ron.inetpsa.stream;

import java.util.List;

class Address{
	String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
}

class Employee{
	List<Address> list;

	public List<Address> getList() {
		return list;
	}

	public void setList(List<Address> list) {
		this.list = list;
	}

	@Override
	public String toString() {
		return "Employee [list=" + list + "]";
	}
	
	
}
public class Temp890 {

	public static void main(String[] args) {
		Employee e = new Employee();
		System.out.println(e.getList() != null && !e.getList().isEmpty());

	}

}
