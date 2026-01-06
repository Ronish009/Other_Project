package com.ron.inetpsa;

enum Check{
	S1("%,@,$");
	private String s;

	private Check(String s) {
		this.s = s;
	}
	public String s() {
		return s;
	}
}
public class Test1 {
	public static void main(String[] args) {
		String s1 = "mynameis%Ronish";
		int i=0,j=0;
		char[] c = s1.toCharArray();
		for(String c1:Check.S1.s().split(",")) {
			System.out.println(c1);
			if(s1.contains(c1)) {
				i++;
			}else {
				j++;
			}
		}
		System.out.println(i);
		System.out.println(j);
	}
}
