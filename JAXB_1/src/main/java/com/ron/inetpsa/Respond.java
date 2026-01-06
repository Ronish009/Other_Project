package com.ron.inetpsa;

class Emp{
	String name;

	Emp(){
		
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = "Ronish";
	}
	
	public void setName1(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return name;
	}
}
public class Respond {

	public static void main(String[] args) {
		Emp e = new Emp();
		e.setName("s");
		
		Emp e1 = new Emp();
		e1.setName1("r");
		
		System.out.println(e);
		System.out.println(e1);
		

	}

}
