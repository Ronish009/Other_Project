package com.ron.inetpsa;

class A{
	A(){
		System.out.println("A");
	}
}
class B extends A{
	B(){
		System.out.println("B");
	}
}
public class Test2 {

	public static void main(String[] args) throws ClassNotFoundException {
		B b = new B();
		Class c = Class.forName("com.ron.inetpsa.B");
		System.out.println("Completed");

	}

}
