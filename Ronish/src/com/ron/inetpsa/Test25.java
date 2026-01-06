package com.ron.inetpsa;


class CommonDefs {
	public static final String ADMINSTATE_IS = "In Service";

	public static final String ADMINSTATE_OOS = "Out Of Service";

	public static final String ADMINSTATE_NIS = "Not In Service";

	public static final String ADMINSTATE_NA = "--";// "notApplicable";

	public static final String ADMINSTATE_UNKNOWN = "unknown";

	public static final String ADMINSTATE_INCONSISTENT = "Inconsistent";

	public static final String ADMINSTATE_PARTIAL = "Partial";
}

enum SERVICESTATE {
    IN_SERVICE(CommonDefs.ADMINSTATE_IS), OUT_OF_SERVICE(
            CommonDefs.ADMINSTATE_OOS), NOT_APPLICABLE(
            CommonDefs.ADMINSTATE_NA), UNKNOWN(
            CommonDefs.ADMINSTATE_UNKNOWN),INCONSISTENT(
                    CommonDefs.ADMINSTATE_INCONSISTENT),PARTIAL(
                            CommonDefs.ADMINSTATE_PARTIAL);
    private String text;

    SERVICESTATE(String text) {
        this.text = text;
    }
    public String getText() {
        return this.text;
    }
    public static SERVICESTATE fromString(String text) {
        SERVICESTATE temp = SERVICESTATE.NOT_APPLICABLE;
        if (text != null) {
            for (SERVICESTATE s : SERVICESTATE.values()) {
                if (text.equalsIgnoreCase(s.text)) {
                    temp = s;
                }
            }
        }
        return temp;
    }
    public static String getServiceStateFromValue(int value) {
        String retVal = NOT_APPLICABLE.getText();
        SERVICESTATE[] values = SERVICESTATE.values();
        for (SERVICESTATE serviceState : values) {
            int ordinal = serviceState.ordinal();
            if (value == ordinal) {
                retVal = serviceState.getText();
            }
        }
        return retVal;
    }
}
public class Test25 {
	public static void main(String args[]) {
		System.out.println(SERVICESTATE.getServiceStateFromValue(1));
		System.out.println(SERVICESTATE.fromString(CommonDefs.ADMINSTATE_NA).ordinal());
		System.out.println(SERVICESTATE.IN_SERVICE);
	}
}


