package com.ron.inetpsa.enums;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class Replace {
    
	public static Map<String, String> replaceWith() {

		Map<String, String> map = new HashMap<>();
		map.put("vikas", "ronish");
		return map;

	}
	
	public static String replaceWords(String str, Map<String, String> map) {
		for (Map.Entry<String, String> entry : map.entrySet()) {

			if (str.contains(entry.getKey())) {
				str = str.replace(entry.getKey(), entry.getValue());
			}
		}
		return str;
	}
	public static void main(String[] args) {
		Map<String, String> m = replaceWith();
		Path file = Paths.get("C:\\MYWorkspace\\JAVA_8\\src\\Vikas.txt");
		try {
			Stream<String> lines = Files.lines(file, Charset.forName("UTF-8"));
			List<String> replacedLine = lines.map(line -> replaceWords(line, m))
					.collect(Collectors.toList());
			Files.write(file, replacedLine, Charset.forName("UTF-8"));
			lines.close();
			System.out.println("Done");
			
		}catch (IOException e) {
			e.printStackTrace();
		}
	}

}
