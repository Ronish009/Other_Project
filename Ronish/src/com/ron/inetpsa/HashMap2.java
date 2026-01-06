package com.ron.inetpsa;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Properties;

class RonishException extends RuntimeException{
	public RonishException(String s) {
		super(s);
	}
}

public class HashMap2 {

	public static void main(String[] args) throws ClassNotFoundException {
		Hashtable<Integer, Integer> map = new Hashtable<>();
        map.put(1, 2);
        map.put(2, 3);     
       String f= "com/ron/inetpsa/abc.properties";
       Class c = Class.forName("com.ron.inetpsa.HashMap2");
       System.out.println(c);
       InputStream i = c.getClassLoader().getResourceAsStream(f);
       System.out.println(i);
       System.out.println("=========FInding Keys from the file====================");
       try {
    	   Properties p =new Properties();
    	   p.load(i);
    	   Enumeration e = p.elements();
    	   while(e.hasMoreElements()) {
    		   Integer a = Integer.parseInt((String)e.nextElement());
    		   Integer b  = Integer.parseInt(p.getProperty((String)e.nextElement()));
    		   System.out.println(a);
    	   }
       }catch (RonishException | IOException e) {
		throw new RonishException("File Found");
	}
    
	}
}
