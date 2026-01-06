package com.ron.inetpsa;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

class Red{
	int score;
	String color;
	public Red(int score, String color) {
		super();
		this.score = score;
		this.color = color;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	
}
public class HashMap1 {
	public static void main(String[] args) {
       List<Red> list = Arrays.asList(new Red(2, "RED"), new Red(3, "RED"), new Red(4, "RED1"));
      int sum =  list.stream().filter(a->a.getColor().equalsIgnoreCase("RED")).mapToInt(a->a.getScore()).sum();
       System.out.println(sum);
	}
}
