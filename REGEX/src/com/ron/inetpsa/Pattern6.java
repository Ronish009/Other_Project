package com.ron.inetpsa;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Pattern6 {
	public static void main(String[] args) throws IOException {
		 Pattern p =Pattern.compile("[0|91]?[7-9][0-9]{9}");
		 PrintWriter p1 = new PrintWriter("C:\\MYWorkspace\\REGEX\\src\\com\\ron\\inetpsa\\output.txt");
		 try {
			
		    BufferedReader br = new BufferedReader(new FileReader("C:\\MYWorkspace\\REGEX\\src\\com\\ron\\inetpsa\\Demo.txt"));
		    String line = br.readLine();
		    while(line !=null) {
		    	Matcher m =p.matcher(line);
		    	while(m.find()) {
		    		p1.println(m.group());
		    	}
		    	line=br.readLine();
		    	
		    }
		 } catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 p1.flush();
		 System.out.println("File data has been transfered");
	}

}
