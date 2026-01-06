package com.ron.inetpsa.stream;

import java.util.Calendar;
import java.util.Date;
import java.util.Optional;

class Date1{
	Date d;

	public Date getD() {
		return d;
	}

	public void setD(Date d) {
		this.d = d;
	}

	@Override
	public String toString() {
		return "Date1 [d=" + d + "]";
	}
	
}
public class Sumit {

	public static void main(String[] args) {
		long l1 = 4;
		long rawOffset = Calendar.getInstance().getTimeZone().getRawOffset();
		Date d = new Date(l1+rawOffset);
		System.out.println(Calendar.getInstance().getTimeZone());
		System.out.println(d);
		System.out.println(new Date(1+19800));
		Calendar c = Calendar.getInstance();
		System.out.println(c.getTime());
		c.setTimeInMillis(20);
		Date1 d2 = new Date1();
		d2.setD(null);
		System.out.println(d2);
		System.out.println(c.getTime());
		
/*
 * Date(long milliseconds)	
 * Creates a date object for the given milliseconds since January 1, 1970, 00:00:00 GMT.
 * */		
	}

}
