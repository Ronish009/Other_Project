package com.ron.inetpsa.stream;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

class EmpTest{
	String nename;
    int rollno;

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	
	public EmpTest(String nename, int rollno) {
		super();
		this.nename = nename;
		this.rollno = rollno;
	}

	public String getNename() {
		return nename;
	}

	public void setNename(String nename) {
		this.nename = nename;
	}

	@Override
	public String toString() {
		return "EmpTest [nename=" + nename + ", rollno=" + rollno + "]";
	}

	
	
	
}
public class StringBuilder1 {

	public static void main(String[] args) {
		/*
		 * List<Integer> aisLevels = Arrays.asList(1,2,3); StringBuilder aisLevelsValueS
		 * = new StringBuilder(); String aisLevelsValue=""; for (Integer aisLevel :
		 * aisLevels) { aisLevelsValue =
		 * aisLevelsValueS.append(aisLevelsValue).append(aisLevel).append(",").toString(
		 * ); aisLevelsValueS.setLength(0); } System.out.println(aisLevelsValue);
		 * List<EmpTest> list25 = Arrays.asList(new EmpTest("10.25.34.12"), new
		 * EmpTest("9.6.7.9"), new EmpTest("10.24.45.67"));
		 * list25.forEach(System.out::println); Function<EmpTest, Integer[]> funArray =
		 * ne->Arrays.stream(ne.getNename().split("\\.")).map(Integer::parseInt).toArray
		 * (Integer[]::new); list25.sort(Comparator.comparing(funArray,
		 * Comparator.comparingInt((Integer[] arr) -> arr[0]) .thenComparingInt(arr ->
		 * arr[1]) .thenComparingInt(arr -> arr[2]) .thenComparingInt(arr -> arr[3]) ));
		 * System.out.println("After Sorting"); list25.forEach(System.out::println);
		 * System.out.println("==================");
		 * 
		 * List<String> s = Arrays.asList("10.43.227.54", "ESM_PSS16II", "/ESM_PSS32",
		 * "NE_54/SUMIT","/ERM_PSS32","-ESM_PSS32"); Collections.sort(s);
		 * System.out.println(s);
		 */
		List<EmpTest> list = Arrays.asList(new EmpTest("10.43.227.54", 1), 
				new EmpTest("ESM_PSS16II", 2), 
				new EmpTest("/ESM_PSS32", 3), 
				new EmpTest("/ERM_PSS32", 4));
		list = list.stream().sorted(Comparator.comparing(EmpTest::getNename)).collect(Collectors.toList());
		list.forEach(System.out::println);
		String s = "%\\\\_RMD\\\\_Shared";
		String s1 = "%_RMD_Shared";
		System.out.println(s);
		System.out.println(s1);
		System.out.println(Integer.parseInt("0"));
		String s6 = "0";
		int result = (int) Double.parseDouble(s6);
		System.out.println(result);
		 String url= "jdbc:oracle:thin:@135.250.207.65:6142:otne";
		 System.out.println(url);
		 int a = 6;
		 Number s100 = 7;
		 Number t1 = 1;
		 Number t2 = 0;
		 Long k =(long) 9;
		 Set<Long> s009 = new HashSet<Long>();
		 s009.add(k);
		 if(t1.intValue()==s009.size()) {
			 System.out.println("Rock");
		 }
		 Long s2 = Long.parseLong(s6.toString());
		 System.out.println(s2.intValue());
			/*
			 * Boolean b= null; String f1 = "1.0"; int a6 = Integer.parseInt(f1);
			 * System.out.println(a6);
			 */
		 System.out.println("Ronish");
		 String r7 = "7.0";
		 Double s10 = Double.parseDouble(r7);
		 System.out.println(((Number)s10).intValue());
		 
	}	
}
