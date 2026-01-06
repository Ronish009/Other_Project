package com.ron.inetpsa;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Pattern4 {

	public static void main(String[] args) {
		Pattern p = Pattern.compile("a*");
		Matcher m = p.matcher("ababbaab aaba");
		while(m.find()) {
			System.out.println(m.start() + " - "+m.end() + " - "+m.group());
		}

	}

}
