package com.ron.inetpsa;

import java.util.HashMap;
import java.util.Map;

import javax.xml.bind.JAXBElement;

public class Driver {

	public static void main(String[] args) {
		Map<String, String> map = new HashMap<String, String>();
		map.put("Ronish", "31");
		map.put("Salman", "57");
		for(JAXBElement<String> c : Mapper.mapToXml(map)) {
			System.out.println(c.getName());
		}

	}

}
