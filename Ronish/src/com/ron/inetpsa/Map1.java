package com.ron.inetpsa;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Map1 {

	public static void main(String[] args) {
		Map<Integer, String> map = new HashMap<Integer, String>();
		map.put(1, "Ronish");
		map.put(2, "salman");
		map.put(3, "sachin");
		for(Iterator<Integer> it= map.keySet().iterator();it.hasNext();) {
			Integer i = it.next();
			if(i==3)
				it.remove();
		}
      System.out.println("Final Map : "+map);
      map.keySet().removeIf(i->{
    	 if(i==2)
    		 return true;
    	 return false;
      });
	  System.out.println("Map : "+map);
	}

}
