package com.ron.inetpsa.default1;

import java.awt.Window.Type;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

class Emp89{
	int link;

	public int getLink() {
		return link;
	}

	public void setLink(int link) {
		this.link = link;
	}
	
}
enum OBJECTSCOPE {
	Mated(100);
	private Integer text;
	 OBJECTSCOPE(int text) {
         this.text = text;
     }
	 OBJECTSCOPE(Integer text) {
         this.text = text;
     }
     public Integer getText() {
         return this.text;
     }
	 public static OBJECTSCOPE fromString(Integer text) {
         OBJECTSCOPE temp = OBJECTSCOPE.Mated;
         if (text != null) {
             for (OBJECTSCOPE s : OBJECTSCOPE.values()) {
                 if (text == s.text) {
                     temp = s;
                 }
             }
         }
         return temp;
     }
	 
	  public static Integer getObjectScopeFromValue(int value) {
          Integer retVal = Mated.getText();
          OBJECTSCOPE[] values = OBJECTSCOPE.values();
          for (OBJECTSCOPE objectScope : values) {
              int ordinal = objectScope.ordinal();
              if (value == ordinal) {
                  retVal = objectScope.getText();
              }
          }
          return retVal;
      }
	 
	 
}
public class Temp {
	
	public static void test(String r, Integer r1) {
		System.out.println(new Object() {}
        .getClass().getEnclosingMethod().getName());
		System.out.println(new Object() {}
        .getClass().getEnclosingMethod().getParameterTypes());
	}
	public static void test1(String r, Integer r1) {
		System.out.println(new Object() {}
        .getClass().getEnclosingMethod().getName());
		System.out.println(new Object() {}
        .getClass().getEnclosingMethod().getParameterTypes());
	}

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		list.add(1);
		System.out.println(list);
		list.clear();
		System.out.println(list);
		String a = " ";
		System.out.println(a.length());
		int a1=7;
		int b1=6;
		HashMap<String, String> hm = new HashMap<String, String>();
		System.out.println("Ronish" +hm.isEmpty());
		String s = "234,456";
		String[] s1 = s.split(",");
		for(String s6 : s1) {
			System.out.println(s6);
		}
		hm.put("Ronish", s);
		System.out.println(hm);
		test("Ronish",1);
		System.out.println("====1");
		System.out.println(new Object() {}
        .getClass().getEnclosingMethod().getName());
		System.out.println("====2");
		System.out.println(new Object() {}
                .getClass().getEnclosingMethod().getParameterTypes());
		System.out.println("Ron");
		for(Class c : new Object() {}.getClass().getEnclosingMethod().getParameterTypes()) {
			System.out.println(c.getTypeName());
		}
		System.out.println("End");
		Temp t = new Temp();
		Class<?> c = t.getClass();
		System.out.println("====3");
		System.out.println(c);
		System.out.println("====");
		Method[] m = c.getDeclaredMethods();
		System.out.println(m);
		for(Method m1 :m) {
			System.out.println(m1.getName());
		}
		System.out.println("============");
		for(Method m1 :m) {
			System.out.println(m1.getName() + " ==>");
			for(java.lang.reflect.Type t2: m1.getGenericParameterTypes()) {
				System.out.println(t2.getTypeName());
			}
			    System.out.println("Return Type ==> ");
				System.out.print(m1.getGenericReturnType());
			}
			System.out.println("=========");
			  String s4 = "'" + "\',\'" + new String("1CE100");
			  System.out.println(s4);
			  StringBuilder s9 =  new StringBuilder();
			  s9.append("1CE100").append(",").append("12CE120").append(",").append("12CE121").append(",").append("S13X100").append(",").append("1UD200").append(",").append("20P200").append(",").append("30SE300")
			  .append(",").append("6SE300").append(",").append("1ETY100");
			  String[] s11 = s9.toString().split(",");
			  String finalString = "";
			  for(String s13: s11) {
				 finalString+="'" +s13 +"\',";
			  }
			  String cardNamesList = finalString.substring(0, finalString.lastIndexOf(","));
			 // System.out.println(s21);
			  Set<String> deletedVsid = new HashSet();
			  deletedVsid.add("ta1");
			  HashMap<String, String> map32 = new HashMap<String, String>();
			  HashMap<String, String> map33 = new HashMap<String, String>();
			  map32.put("ta", "ta1");
			  map32.put("tv", "tb1");
			  String tpid = "ta,tv";
			  for(String s13 : tpid.split(",")) {
				 String vsidM =  map32.get(s13);
				 System.out.println(vsidM);
				 if(deletedVsid.contains(vsidM))
					 continue;
				 map33.put(vsidM, s13);
			  }
			  System.out.println(map33);
			  String d = "asd";
			  d= "fg";
			  System.out.println(d);
			  Map<Integer, Integer> map78 = new HashMap<Integer, Integer>();
			  map78.put(1, 12);
			  List<Map<Integer, Integer>> list45 = new ArrayList<>();
			  list45.add(map78);
			  System.out.println(list45);
			  System.out.println(map78);
			
			  System.out.println(list45);
			Set<Integer> s88 = new HashSet<Integer>();
			s88.add(48);
			List<Long> list88 = new ArrayList<Long>();
			list88.add(new Long(48));
			System.out.println(list88);
			if(s88.contains(list88.get(0).intValue())) {
				System.out.println("hi");
			}
			Emp89 e =new Emp89();
			e.setLink(1);
			Emp89 e1 =new Emp89();
			e1.setLink(2);
			Emp89 e3 =new Emp89();
			e3.setLink(1);
			List<Emp89> e99 = Arrays.asList(e,e1,e3);
			System.out.println(e99.stream().filter(v->v.getLink()==1).count());
			
			// Deletion
			Map<Integer, Integer> mapA = new HashMap<>();
			mapA.put(100,1); //m1
			mapA.put(125,2); //m1_1
			Map<Integer, Integer> mapB = new HashMap<>();
			mapB.put(120,4); //"C10"
			mapB.put(100,3); //"C6",
			Map<Integer, Integer> mapInsertion = new HashMap<>();
			Map<Integer, Integer> mapDeletion = new HashMap<>();
			  for(Integer i1:mapA.keySet()) {
				  if(mapB.get(i1)!=null) {
					  if(mapB.containsKey(i1)) {
						  mapInsertion.put(i1, mapA.get(i1));
						  mapDeletion.put(i1, mapB.get(i1));
					  }
				  }
				 
				 System.out.println(mapInsertion);
				 System.out.println(mapDeletion);
			}
			  Map<String, String> map = new HashMap<String, String>();
			  if(!map.isEmpty()) {
				  System.out.println("Ronish");
			  }
			  Map<Integer, Integer> map91 = new ConcurrentHashMap<Integer, Integer>();
			  Map<Integer, Integer> map92 = new ConcurrentHashMap<>();
			  //map91.put(235, 22954);
			  //map91.put(236, 23005);
			  //map92.put(235, 23020);
			  //map92.put(236, 23097);
			  //map92.put(237, 23126);
			  //map92.put(237, 23126);
			  //map91.put(235, 22954);
			  System.out.println(map91);
			  System.out.println(map92);
			  /*map91.remove(map91.keySet());
			  System.out.println("=================");
			  System.out.println(map91);
			  System.out.println(map92);
			  Iterator<Integer> itr = map91.keySet().iterator();
			  Integer key;
			  while (itr.hasNext()) {
			      Integer key8 = itr.next();
			      if (!map92.containsKey(key8)) {
			          itr.remove();
			          map92.remove(key8);
			      }
			  }*/
			 
			  map91.keySet().stream().filter(a3->!map92.containsKey(a3) || map92.containsValue(map91.get(a3))).forEach(k->{
				  map91.remove(k);
				  map92.remove(k);
			  });
			  System.out.println(map91);
			  System.out.println(map92);
			  map92.keySet().stream().filter(a3->!map91.containsKey(a3) || map91.containsValue(map92.get(a3))).forEach(k->{
				  map91.remove(k);
				  map92.remove(k);
			  });
			  Map<Integer, Integer> map781 = new HashMap<Integer, Integer>();
			  Map<Integer, Integer> map791 = new HashMap<Integer, Integer>();

			  System.out.println(map91);
			  System.out.println(map92);
			  map781.putAll(map91);
			  map791.putAll(map92);
			  System.out.println("Ronish "+map781);
			 System.out.println("Expected Result ->  236=23020, 236=23005");
			 String tpnativeName = "11QCE12X-2-9-M1";
			 String tpnativeName1 = "11QCE12X-2-9-C20";
				String checkDelimiter = "-";
				String prefixCharacter="M";
			Boolean b11 = tpnativeName.toUpperCase().substring(tpnativeName.lastIndexOf(checkDelimiter)+1).startsWith(prefixCharacter);
			Boolean b2 = tpnativeName1.toUpperCase().substring(tpnativeName1.lastIndexOf(checkDelimiter)+1).startsWith(prefixCharacter); 
           System.out.println(b11 +"   "+b2);
           
           Map<Integer, Integer> tempCreation = new ConcurrentHashMap<>();
			Map<Integer, Integer> tempDeletion = new ConcurrentHashMap<>();
			tempCreation.put(236, 23020);
			tempDeletion.put(236, 23016);
			System.out.println(tempCreation);
			System.out.println(tempDeletion);
			for(Integer vsid : tempCreation.keySet()) {
				Integer tpid2 = tempCreation.get(vsid);
				Integer tpid3 =  tempDeletion.get(vsid);
				String tpnativeName2 = "11QCE12X-2-9-M1";
				String tpnativeName3 = "11QCE12X-2-9-C20";
				Boolean b3 = tpnativeName2.toUpperCase().substring(tpnativeName2.lastIndexOf(checkDelimiter)+1).startsWith(prefixCharacter);
				Boolean b4 = tpnativeName3.toUpperCase().substring(tpnativeName3.lastIndexOf(checkDelimiter)+1).startsWith(prefixCharacter);
				System.out.println(b3);
				System.out.println(b4);
				System.out.println(!b3&&b4);
				System.out.println((b3&&!b4));
				if(!((!b3&&b4) || (b3&&!b4))) {
			    	tempCreation.remove(vsid);
			    	tempDeletion.remove(vsid);
			    }
			}
			System.out.println(tempCreation);
			System.out.println(tempDeletion);
			System.out.println(OBJECTSCOPE.getObjectScopeFromValue(100));
			System.out.println(OBJECTSCOPE.fromString(100));
			System.out.println(OBJECTSCOPE.Mated.valueOf("MATED"));
	}
	
		
	//Class<?> c = this.getClass();  
    //arg[0] = Integer.class;  
 //   Method mthd1 = class1.getDeclaredMethod("showIntegermethod", arg);  
    //System.out.println("method 2 = " + mthd1.toString());  
    //cardNamesList="'1CE100','12CE120','12CE121','S13X100','1UD200','20P200','30SE300','6SE300','1ETY100','18CE300";
           
    
}

