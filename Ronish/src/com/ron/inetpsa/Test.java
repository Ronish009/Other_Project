package com.ron.inetpsa;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class Test {
	public static void main(String[] args) throws IOException {
		String s = "C:/MYWorkspace/File";
		File file =new File(s);
		String[] s2 = file.list();
		for(String s1:s2)
			System.out.println(s1);
		System.out.println("=====================================");
		Stream<Path> st1 = Files.list(Paths.get(s));
		st1.forEach(System.out::println);
		System.out.println("=====================================");
		Stream<Path> st2 = Files.list(Paths.get(s));
		st2.filter(Files::isDirectory).forEach(System.out::println);
		
		

	}

}
