package com.ron.inetpsa;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Pattern2 {

	public static void main(String[] args) {
		Pattern p =Pattern.compile("[^0-9 a-z]");
		Matcher m = p.matcher("as1sas4dsd5fds4@");
		while(m.find()) {
			System.out.println(m.start() + " - " +m.end() + " - "+m.group());
		}

	}

}
