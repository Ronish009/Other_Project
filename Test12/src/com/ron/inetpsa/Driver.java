package com.ron.inetpsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Driver {
public static void main(String...ronish) {
	int i=0;
	int cntEntries=0;
	int fetchComplete = 1 ;
	List<Integer> markList = new ArrayList<Integer>();
		int iterator = 0;
		while (fetchComplete == 1 && iterator < 8) {
			cntEntries=0;	

		markList = Arrays.asList(2,2,2,2,2,2,2,2);

	if (!markList.isEmpty()) {
		for (int mark : markList) {
			if (mark == 0) {
				cntEntries = cntEntries + 1;
			} else if (mark == 2) {
				fetchComplete = 2;
				break;
			}
		}// end for
		if (cntEntries == markList.size()) {
			fetchComplete = 0;
		}
	}
	System.out.println("fetchComplete"+fetchComplete);
	if(fetchComplete == 1) {
	System.out.println("Delay");
	}
	else if(fetchComplete == 2) {
		break;
	}
	iterator++;
}
	}
}

	

