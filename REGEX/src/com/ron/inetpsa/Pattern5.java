package com.ron.inetpsa;

import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.annotation.processing.SupportedSourceVersion;

public class Pattern5 {
	public static void main(String[] args) {
	Pattern p = Pattern.compile("[012]?[1-9]{3}");
	Matcher m = p.matcher("8123");
	while(m.find()) {
	  System.out.println(m.group());
	}
   System.out.println("Completed");
   }
}
