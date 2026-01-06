package com.ron.inetpsa;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Pattern7 {

	public static void main(String[] args) {
		Pattern  p = Pattern.compile("(\\w{1,}-[1-9][0-9]?[0-9]?-)([2-9]|1[0-7])(-M[1-4])");
		Matcher m = p.matcher("11QCE12X-1-2-M1");
		while(m.find()) {
			System.out.println(m.group());
		}
		Pattern p2 = Pattern.compile("\\w{4,}");
		Matcher m1 = p2.matcher("QCEE");
		while(m1.find()) {
			System.out.println(m1.group());
		}

	}

}
