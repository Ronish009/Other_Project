package com.ron.inetpsa.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

class Emp25{
	Integer Id;
	String Path;
	Emp25(){
		
	}
	public Emp25(Integer id, String path) {
		super();
		Id = id;
		Path = path;
	}
	public Integer getId() {
		return Id;
	}
	public void setId(Integer id) {
		Id = id;
	}
	public String getPath() {
		return Path;
	}
	public void setPath(String path) {
		Path = path;
	}
	@Override
	public String toString() {
		return "Emp25 [Id=" + Id + ", Path=" + Path + "]";
	}
	
}
public class Test444 {
	public static void main(String[] args) {
		List<Emp25> list = Arrays.asList(new Emp25(1, "/Best Practices/ERP TEmp25late"), new Emp25(2, "/Best Practices/ERP TEmp25late/ERP TEmp25late"));
		list.forEach(System.out::println);
		Integer s = 1;
		Emp25 e = list.stream().filter(a->a.getId()==s).findAny().orElse(null);
		Emp25 e2 = list.stream().filter(Objects::nonNull).filter(a->a.getId()==1).findAny().orElse(null);
		System.out.println(e);
		System.out.println(e2);
		if(e!=null) {
			System.out.println(e.getId());
			System.out.println(e.getPath());
		}
	   Emp25 e25 =list.stream().filter(a->a.getId()==1).findAny().orElse(null);
		System.out.println(e25);
		Emp25 e7 = new Emp25();
		String a="a";
		String b="b";
		String c= a+b;
		System.out.println(c);
	}

}
