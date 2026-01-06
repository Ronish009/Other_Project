package com.ron.inetpsa;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.xml.bind.JAXBElement;
import javax.xml.namespace.QName;

public class Mapper {
	public static List<JAXBElement<String>> mapToXml(Map<String, String> map) {
        List<JAXBElement<String>> entries = new ArrayList<JAXBElement<String>>();
        
        for (Map.Entry<String, String> entry : map.entrySet()) {
            entries.add(new JAXBElement<String>(new QName(entry.getKey()),
                    String.class, entry.getValue()));
        }
        return entries;
    }

}
