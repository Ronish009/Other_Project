package com.ron.inetpsa;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Pattern3 {

	public static void main(String[] args) {
		Pattern p =Pattern.compile("\\W");
		Matcher m = p.matcher("ab sd ss");
		while(m.find()) {
			System.out.println(m.start() + " - " +m.end() + " - "+m.group());
		}

	}

}
