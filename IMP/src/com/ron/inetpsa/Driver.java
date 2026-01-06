package com.ron.inetpsa;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Driver {
	//static List<FolderDetail> finallist = new ArrayList<FolderDetail>();
	//static Integer currentid=0;
	//static Integer parentid=0;
	//Integer currentid = 0;
	public static List<FolderDetail> Transformation(List<Node> list, Integer parentid, Integer rootid, String str){
		List<FolderDetail> finallist = new ArrayList<FolderDetail>();
		List<Integer> tempValue = new ArrayList<Integer>();
		Integer currentid = rootid;
		for(Node n : list) {
			
			FolderNode n1 = (FolderNode)n;
			String currentPath = (parentid==0)?"/"+n1.getId():str+"/"+n1.getId();
			FolderDetail f = new FolderDetail();
			f.setId(currentid);
			f.setFolderId(currentid);
			f.setParent(parentid==0?new Integer(0):parentid);
			f.setPath(currentPath);
			f.setName(n1.getLabel());
			f.setKey(n1.getLabel().replace(" ", "_"));
			f.setFolder(n1.getChildren().size()>0?Boolean.TRUE:Boolean.FALSE);
			f.setOwner("admin");
			f.setIsUserFolder("false");
			finallist.add(f);
			if(n1.getChildren().size()>0) {
				//Transformation(n1.getChildren(), currentid, ++currentid, "");
				finallist.addAll(Transformation(n1.getChildren(), currentid, ++currentid, ""));
			}
			//System.out.println(currentid);
			currentid=finallist.get(finallist.size()-1).getId();
			currentid++;
			//System.out.println("======================");
			//System.out.println(currentid);
			//System.out.println((String)null);
		}
		
		return finallist;
	}
	
	public static List<FolderDetail> ExtractTransformation(List<FolderDetail> list1, Integer i){
		List<FolderDetail> finallist = new ArrayList<FolderDetail>();
		Integer a =i;
		
		for(FolderDetail f: list1) {
			if(f.parent==a) {
			int sk = Boolean.compare(f.getFolder(), Boolean.TRUE);
			System.out.println(sk);
			if(sk==0) {
				System.out.println("Ronish --> "+f.id);
				finallist.addAll(ExtractTransformation(list1, f.id));
				
			}else {
				System.out.println(f);
				finallist.add(f);
			}
			}
			
		}
		return finallist;
	}
	private static List<Node> items = new ArrayList<Node>();
	public static void main(String[] args) {
		FolderNode tempNode;
		tempNode= new FolderNode("Best Practices", "Best Practices");
		FolderNode tempNode1;
		tempNode1=new FolderNode("Best Practices/LAG Templates", "LAG Templates");
		tempNode1.getChildren().add(new FolderNode("Best Practices/LAG Templates/LAG_USAGE_IN_ERP_OVER_LAG","LAG_USAGE_IN_ERP_OVER_LAG"));
		tempNode1.getChildren().add(new FolderNode("Best Practices/LAG Templates/LAG_USAGE_IN_ELINE_EPL_SERVICES","LAG_USAGE_IN_ELINE_EPL_SERVICES"));
		tempNode.getChildren().add(tempNode1);
		items.add(tempNode);
		FolderNode tempNode21;
		tempNode21= new FolderNode("Best Practices/Fronthaul", "Fronthaul");
		FolderNode tempNode22;
		tempNode22 = new FolderNode("Best Practices/Fronthaul/Service Templates", "Service Templates");
		tempNode22.getChildren().add(new FolderNode("Best Practices/Fronthaul/Service Templates/Service_EPL_CPRIn", "Service_EPL_CPRIn"));
		tempNode22.getChildren().add(new FolderNode("Best Practices/Fronthaul/Service Templates/Service_EPL_AccessIngressQoS_IP", "Service_EPL_AccessIngressQoS_IP"));
		tempNode21.getChildren().add(tempNode22);
		items.add(tempNode21);
		FolderNode tempNode23;
		FolderNode tempNode24;
		FolderNode tempNode25;
		FolderNode tempNode30;
		tempNode23 = new FolderNode("Best Practices/Service Templates", "Service Templates");
		tempNode30 = new FolderNode("Best Practices/Service Templates/MPLS-TP", "MPLS-TP");
		tempNode24 = new FolderNode("Best Practices/Service Templates/MPLS-TP/EPL", "EPL");
		tempNode25 = new FolderNode("Best Practices/Service Templates/MPLS-TP/EPL/Service_EPL_AccessIngressQoS_IP", "Service_EPL_AccessIngressQoS_IP");
		//tempNode23.getChildren().add(new FolderNode("Best Practices/Service Templates/MPLS-TP", "MPLS-TP"));
		tempNode24.getChildren().add(tempNode25);
		tempNode30.getChildren().add(tempNode24);
		tempNode23.getChildren().add(tempNode30);
		items.add(tempNode23);
		items.get(2);
		Integer p =0;
		Integer temp=0;
		
	    Transformation(items, temp, temp+1,"");
		System.out.println(items);
		System.out.println("=========================");
		List<FolderDetail> l1 = Transformation(items, temp, temp+1,"");
		System.out.println(l1);
		System.out.println("=========================");
		List<FolderDetail> l2 = ExtractTransformation(l1, 1);
		System.out.println(l2);
		FolderDetail f56 = l2.stream().filter(a->a.getId()==4).findAny().orElse(null);
		System.out.println(f56);
		String s78 = f56.getPath();
		System.out.println(s78.replaceFirst("/", ""));
		

	}

}
