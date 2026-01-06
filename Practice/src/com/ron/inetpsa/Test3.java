package com.ron.inetpsa;

import java.util.stream.Stream;

enum REMARK{

    MEP_MISSING("MEP is missing"), MD_MISSING("MD is missing"), MA_MISSING("MA is missing"),
    SAP_MISSING("SAP is missing"), ACCESS_SAPS("Atleast 2 access SAPs should be there for a service"),
    VPLS_MISSING("VPLS is missing"), SHG_MISSING("SHG is missing"), SHG_PORT("SHG port is missing"),
    OAM_MISSING("Proactive OAM test case is missing"), RMDVPLS_MISSING("RMD VPLS or Sap is missing");

    String remark;

    REMARK(String remark) {
        this.remark = remark;
    }

    public String getRemark() {
        return this.remark;
    }
    
    public static Stream<REMARK> stream() {
        return Stream.of(REMARK.values()); 
    }
}
public class Test3 {

	public static void main(String[] args) {
		String s = "MEP is missing.SAP is missing";
		String[] s1= s.split("\\.");
		for(String s2:s1) {
			
		}
	}
}
