package com.ron.inetpsa.default1;

class Sumit{
	int id;
	String name;
	public Sumit(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	@Override
	public boolean equals(Object obj) {
	 Sumit s = (Sumit)obj;	
     return id==s.id && name.equals(s.name);
	}
}

public class Salman {
	public static void main(String[] args) {
		Sumit s1 =  new Sumit(1, "Sumit"); //235235
		Sumit s2 =  new Sumit(1, "Sumit");// 35325
		System.out.println(s1.equals(s2));
		String s= "sumit";
		String s4 ="sumit";
		System.out.println(s==s4);
		
	}

}
