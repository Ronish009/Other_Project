package com.ron.inetpsa.stream;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

class Address{
	String address;

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Address [address=" + address + "]";
	}
	
	
}
class Student{
	int rollno;
    Address ad;
	public Address getAd() {
		return ad;
	}

	public void setAd(Address ad) {
		this.ad = ad;
	}

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	@Override
	public String toString() {
		return "Student [rollno=" + rollno + ", ad=" + ad + "]";
	}
	
}
public class Example1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       final int a=10;
       String str1="";
       System.out.println(str1==null);
       System.out.println(a);
       int a1 = 0x00000000; // 00000000
       int a2 = 0x00000000 | 3;
       System.out.println(a1);
       System.out.println(a2);
       Student s = new Student();
       List<Student> list = new ArrayList<Student>();
       list.add(s);
      
       
       System.out.println(list);
       s.setRollno(1);
       Address ad1 = new Address();
       ad1.setAddress("DELHI");
       s.setAd(ad1);
       System.out.println(list);
       int b2 = 4<<16 + 155;
       System.out.println(b2);
       Object o = "1";
       Object o1 ='1';
       Object o2 = 1;
       String s3 = (String)o;
       //BigDecimal b6 = (BigDecimal)s3;
       BigDecimal b7 = new BigDecimal(s3);
       BigDecimal b = new BigDecimal("12341234121.1234");
       Integer a8 = new Integer(1234567890);
       System.out.println(a8);
       System.out.println("Ronish -->" +b.intValue());
       int vsid = b7.intValue();
       System.out.println(vsid);
       Object a91[] = new Object[3];
       System.out.println(a91[1]);
      Student s67 = new Student();
      
      List<Integer> list678 = new ArrayList<Integer>();
      list678.add(1);
      list678.add(2);
      System.out.println("Hi");
      Integer[] arr=list678.stream().toArray(Integer[]::new);
      Arrays.stream(arr).forEach(System.out::println);  
       
	}

}
