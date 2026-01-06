package com.ron.inetpsa;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
// Checking the normal character in the String
public class Pattern1 {

	public static void main(String[] args) {
		Pattern p =Pattern.compile("ab");
		Matcher m = p.matcher("ababbaba");
		int count=0;
		while(m.find()) {
			count++;
			System.out.println(m.start() + " "+m.end() + "  "+m.group());
		}
	System.out.println("Occurence "+count);
	}
}
