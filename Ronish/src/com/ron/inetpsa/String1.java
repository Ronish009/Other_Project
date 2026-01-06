package com.ron.inetpsa;

public class String1 {
public static void main(String...ronish) {
	String temp1="ron1";
	int temp2=1;
	String sql = "select tp.name, ts.value from TP tp inner join TS ts "
			+ "where temp1 =" + "\'"+temp1+"\'"+  "AND temp2 = "+temp2;
	System.out.println(sql);
	String theFirst = "Java Programming";
	String ROM = "\"" + theFirst + "\"";
	System.out.println(ROM);
}
}
