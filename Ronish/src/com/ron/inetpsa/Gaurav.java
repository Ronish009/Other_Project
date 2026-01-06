package com.ron.inetpsa;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Gaurav {

	public static boolean Iseven(Integer i) {
		return i%2==0;
	}
	public static void main(String[] args) {
		List<String> list =
				Arrays.asList("T24PS2-1-4-M1=PortSyncParamData [tpId=484, vsOperationalMode=2, psId=0]"
						, "T24PS1-1-3-M2=PortSyncParamData [tpId=503, vsOperationalMode=2, psId=0]");
		long i = list.stream().filter(x->x.contains("M1") || x.contains("M2")).count();
		if(i==2) {
			System.out.println("Wecome Gaurav");
		}

		List<Integer> list1 = Arrays.asList(1,2,3,4,5,6);
		Map<Boolean, List<Integer>> map = list1.stream().collect(Collectors.partitioningBy(Gaurav::Iseven));
		for(Map.Entry<Boolean, List<Integer>> me: map.entrySet()) {
			System.out.println(me.getKey() + " ---> "+me.getValue());
		}
	}
}
