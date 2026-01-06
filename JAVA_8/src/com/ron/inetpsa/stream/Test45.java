package com.ron.inetpsa.stream;

import java.util.Optional;
import java.util.function.BiFunction;

class Java8{
	 public static BiFunction<String, Long, String> calculateSharedVplsName = (vplsname,vplsid)->{
	    	int vplsNameLen = vplsname.length();
	    	int vplsLen = String.valueOf(vplsid).length();
	    	int maxlength=25;
	    	String tempVplsName=vplsname;
	    	if(vplsNameLen>=maxlength) {
	    		tempVplsName=Optional.ofNullable(vplsname).filter(str->str.length()!=0).map(str->str.substring(0, maxlength-vplsLen-1)).get();
	    	}
	    	String finalString = tempVplsName+":"+vplsid;
	    	return finalString;
	    };
}
public class Test45 {

	public static void main(String[] args) {
		double a = 16;
		double b = a/3;
		System.out.println(b);

	}

}
