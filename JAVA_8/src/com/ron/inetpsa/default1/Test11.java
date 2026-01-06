package com.ron.inetpsa.default1;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.commons.lang3.ObjectUtils.*;

import org.springframework.util.ObjectUtils;

class School{
	Integer rollno;
	String name;
	public Integer getRollno() {
		return rollno;
	}
	public void setRollno(Integer rollno) {
		this.rollno = rollno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
}

class Ronish786{
	List<School> items;

	public Ronish786() {
		super();
		// TODO Auto-generated constructor stub
	}

	public List<School> getItems() {
		return items;
	}

	public void setItems(List<School> items) {
		this.items = items;
	}

	public Ronish786(List<School> items) {
		super();
		this.items = items;
	}

	@Override
	public String toString() {
		return "Ronish786 [items=" + items + "]";
	}
	
}
public class Test11 {
public static void main(String...ronish) throws Exception{
Map<Integer, Integer> map1 = new ConcurrentHashMap<>();;
Map<Integer, Integer> map2 = new ConcurrentHashMap<>();
map1.put(18, 727);
map1.put(7, 348);
//11QCE12X-6-3-M1
//11QCE12X-6-2-M1
map2.put(46, 1690);
map2.put(18, 742);
//11QCE12X-6-2-C2
//11QCE12X-6-3-C3

map1.put(46, 1690);
map1.put(7, 202);
int a10=0;
String s12=String.valueOf(a10);
String maName = "OAMSvc0000153";
String mamask = maName.substring(6, maName.length());
System.out.println(mamask);
if(mamask.matches("[0-9]+")) {
	System.out.println("Hi");
}
int x = 9;
if(x==9) {
	System.out.println("Hi");
}else if(x<10) {
	System.out.println("hiii");
}else {
	System.out.println("Yes");
}




//11QCE12X-6-3-C1
//11QCE12X-6-3-C3
System.out.println(map1);
System.out.println(map2);

map1.keySet().stream().filter(a3->!map2.containsKey(a3) || map2.containsValue(map1.get(a3))).forEach(k->{
    
	map1.remove(k);
	map2.remove(k);
	});

map2.keySet().stream().filter(a3->!map1.containsKey(a3) || map1.containsValue(map2.get(a3))).forEach(k->{
	map1.remove(k);
	map2.remove(k);
  });			

System.out.println(map1);
System.out.println(map2);
System.out.println("===============================");
Ronish786  r = null;
System.out.println(Objects.isNull(r));
Ronish786 r1 = new Ronish786();
System.out.println(r1);
System.out.println(org.apache.commons.lang3.ObjectUtils.allNotNull(r1));
School s = new School();
s.setName("Ronish");
List<Member> list = new ArrayList<Member>();
Field[] fields = s.getClass().getDeclaredFields();
for(Field f : fields) {
	list.add(f);
}
System.out.println(list);
School s10 = new School();
Object o = s10;
System.out.println();
String s3 = "1710987537667";
Long a = Long.parseLong(s3);
final String DATEFORMAT = "yyyy-MM-dd HH:mm:ss";
final String TIMEZONE_UTC = "UTC";
Date finalDate = new Date();
SimpleDateFormat sdf = new SimpleDateFormat(DATEFORMAT);
//sdf.setTimeZone(TimeZone.getTimeZone(ZoneOffset.UTC));
final String utcTime = sdf.format(a);
System.out.println(utcTime);
TimeZone time_zone = TimeZone.getTimeZone("UTC"); 
SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DATEFORMAT);
simpleDateFormat.setTimeZone(time_zone);
Date date = new Date();



date = simpleDateFormat.parse(utcTime);
System.out.println(date);
// 
String s4 = "1710987537667";
Long a4 = Long.parseLong(s4);
long rawOffset = Calendar.getInstance().getTimeZone().getRawOffset();
System.out.println(rawOffset);
Date d = new Date(a4 + rawOffset);
final String DATEFORMAT1 = "yyyy-MM-dd HH:mm:ss";
final String TIMEZONE_UTC1 = "UTC";
Date finalDate1 = new Date();
SimpleDateFormat sdf1 = new SimpleDateFormat(DATEFORMAT);
//sdf.setTimeZone(TimeZone.getTimeZone(ZoneOffset.UTC));
final String utcTime1 = sdf1.format(a);
System.out.println(utcTime1);
TimeZone time_zone1 = TimeZone.getTimeZone("UTC"); 
SimpleDateFormat simpleDateFormat1 = new SimpleDateFormat(DATEFORMAT);
simpleDateFormat.setTimeZone(time_zone);
Date date1 = new Date();



date1 = simpleDateFormat1.parse(utcTime1);
System.out.println(date1);
String vplsName = "CMA_Subring_Virtual_shared_1CMA_Subring_Virtual_shared_1CMA_Subring_Virtual_CMA_Subring_Virtual_shared_1CMA1shared_1";
String newVplsName = vplsName.substring(0, 32);
int vplsId=12;
int len = 2;
int finalVplsNameLen = newVplsName.length();
vplsName = Optional.ofNullable(newVplsName)
.filter(str -> str.length() != 0)
.map(str -> str.substring(0, finalVplsNameLen - (len+1)))
.orElse(newVplsName);
vplsName = vplsName + ":" + vplsId;

System.out.println(vplsName);
// including _Shared with 32 character
System.out.println("_shared".length());
//32-7=25
int len1 = 2;
String vpl = "";
String vplsName1 = "CMA_Subring_Virtual_shared_1CMA_Subring_Virtual_shared_1CMA_Subring_Virtual_CMA_Subring_Virtual_shared_1CMA1shared_1";
if(vplsName1.length()>25) {
	System.out.println(vplsName.substring(0, 25-len1-1));
	vpl = vplsName1.substring(0, 25-len1-1)+":"+vplsId+"_Shared";
	System.out.println(vpl + "--Length--"+vpl.length());
	
}
System.out.println("");
String vplsName2 = "CMA_Subring_Virtual_";
if(vplsName2.length()>25) {
	System.out.println(vplsName2.substring(0, 25-len1-1));
	vpl = vplsName2.substring(0, 25-len1-1)+":"+vplsId+"_Shared";
	System.out.println(vpl + "--Length--"+vpl.length());
	
}else{
	System.out.println(vplsName2.substring(0, vplsName2.length())+"_Shared");
}

String vplsName3 = "CMA_Subring_Virtual_shared";
if(vplsName3.length()>25) {
	System.out.println(vplsName3.substring(0, 25-len1-1));
	vpl = vplsName3.substring(0, 25-len1-1)+":"+vplsId+"_Shared";
	System.out.println(vpl + "--Length--"+vpl.length());
	
}else{
	System.out.println(vplsName3.substring(0, vplsName3.length())+"_Shared");
}

System.out.println("======starting=======================");
BiFunction<String, String, String> fun = (vplsname,vplsid)->{
	int vplsNameLen = vplsname.length();
	int vplsLen = vplsid.length();
	StringBuffer s1= new StringBuffer();
	// Checking the maximum value without _Shared value, will append in the last. so maximum will be 25
	String finalString = vplsNameLen>=25?s1.append(vplsname.substring(0, 25-vplsLen-1)).append(":").append(vplsid).append("_Shared").toString()
			:s1.append(vplsname).append(":").append(vplsid).append("_Shared").toString();
	return finalString;
};


BiFunction<String, String, String> fun1 = (vplsname,vplsid)->{
	int vplsNameLen = vplsname.length();
	int vplsLen = vplsid.length();
	int maxlength=25;//without _Shared
	// Checking the maximum value without _Shared value, will append in the last. so maximum will be 25
	String s5=vplsname;
	if(vplsNameLen>=maxlength) {
	 	s5=Optional.ofNullable(vplsname).filter(str->str.length()!=0).map(str->str.substring(0, maxlength-vplsLen-1)).get();
	}
	String finalString = s5+":"+vplsid+"_Shared";
	return finalString;
};

System.out.println(fun.apply("CMA_Subring_Virtual_shared_1CMA_Subring_Virtual_shared_1CMA_Subring_Virtual_CMA_Subring_Virtual_shared_1CMA1shared_1", "12"));
System.out.println("=============");
System.out.println(fun1.apply("CMA_Subring_Virtual_shared_1CMA_Subring_Virtual_shared_1CMA_Subring_Virtual_CMA_Subring_Virtual_shared_1CMA1shared_1", "12"));


System.out.println(fun.apply("CMA_Subring_Virtual_shared_1CMA_Subring_Virtual_shared_1CMA_Subring_Virtual_CMA_Subring_Virtual_shared_1CMA1shared_1", "1245789"));
System.out.println("=============");
System.out.println(fun1.apply("CMA_Subring_Virtual_shared_1CMA_Subring_Virtual_shared_1CMA_Subring_Virtual_CMA_Subring_Virtual_shared_1CMA1shared_1", "1245789"));

System.out.println(fun.apply("CMA_Subring_Virtual", "1245"));
System.out.println("=============");
System.out.println(fun1.apply("CMA_Subring_Virtual", "1245"));


System.out.println("=============");
System.out.println(fun.apply("CMA_Subring_Virtualqwerty", "1245"));
System.out.println("=============");
System.out.println(fun1.apply("CMA_Subring_Virtualqwerty", "1245"));
List<School> s89 = new ArrayList<School>();
for(School s34:s89) {
	System.out.println("hiiiiiiiiiiiiiiiiiiiiiii");
}
if(!s89.isEmpty()) {
	System.out.println("Hii");
}
String s78="ss";
if("".equals(s78)) {
	System.out.println();
}
System.out.println(Objects.nonNull(s78));

System.out.println(Objects.isNull(s78));
String packName = "/shelf=1/slot=2	";
packName = packName.replace('=', '-');
packName = packName.replace("/", " : ");
System.out.println(packName);
String[] packNameArr = packName.split(":", 2);
packName = packNameArr[1];
System.out.println(packName);
String cardName= "11QCE12X";
packName = cardName + " " + "(" + packName + " )";
System.out.println("Ronish --> ");
System.out.println(packName);
String tpNativeName = "11QCE12X-1-2-C18";
String[] packNameArray = tpNativeName.split("-");
String packName1 = packNameArray[packNameArray.length - 1];
System.out.println(packName1);
String shelfSlot = new String();
if(packNameArray!=null && packNameArray.length>=4)
{
	shelfSlot = packNameArray[1]+"/"+packNameArray[2];
}
System.out.println(shelfSlot);
String svLanId= "3456";
String cvLanId = "3434";
String zero = "0";
String final1="";
if (svLanId.equals(zero)) {

	final1 = shelfSlot + "/" + packName1 + ":"
			+ cvLanId;

}

else

{

final1 = shelfSlot + "/" + packName1 + ":"
			+ svLanId + "." + cvLanId;

}
System.out.println(final1);
}
}
