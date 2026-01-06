import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

enum OBJECT_TYPE {
	ESM_ERP("Ring"),
    ESM_SERVICE("Service"),
    ESM_PORT("Port"),
    ESM_ERP_SERVICE("ERP Service"),
    ESM_LAG("LAG"),
    ESM_MCLAG("MCLAG"),
    ESM_OAM_TEST("OAM Test"),
    ESM_NETWORK("Network"),
    ESM_OAM_TEST_CASE("OAM Test Case"),
    ESM_SYNC("Triggered"),
    OTN_INFRASTRUCTURE("OTN Infrastructure"),
    OTN_SERVICE("OTN Service"),
    OTN_PATH_SYNC("OTN Path Synchronization"),
    ESM_RMDDISCOVER("RMDDiscovery"),
    ESM_RMD("RMD"),
    OTDR_SCAN("OTDR Scan"),
    ASON_NPA("Ason NPA"),
    ASON_TELINK("TeLink"),
    ASON_LINK("AsonLink"),
    ASON_SNC("AsonSnc"),
    ASON_CTRPLANE("ControlPlaneDomain"),
    ESM_MPLSTP_NPA("MPLSTP NPA"),
    ESM_MPLSTP_TUNNEL("MPLSTP tunnel"),
    ESM_MPLSTP_NPA_PACK("MPLSTP NPA Pack"),
    ESM_MPLSTP_CHANNEL("MPLSTP Channel"),
    ESM_QOS("QoS Policies"),
    PHYSICAL_LINK("Node"),
    LICENSE_MGMT("License Management"),
    CHANGE_NE_PASSWORD("Change NE Password"),
    ESM_MUTIPORT_QOS("QoS MutiPort Policies"),
    PING_SWEEP("Network Scan"),
    ESM_SAT("SAT"),
    ESM_PACKET_SWITCH("Packet Switch"),
    PM_BIN("PM Bin"),
    IMPORT_FIBER("IMPORT FIBER ROUTES"),
    SET_TIME_ZONE("SET TIME ZONE"),
    GRI("Global Remote Inventory"),
    CURRENT_PM("Current PM"),
    TCM("TCM"),
    CPM_TCA("Cpm Tca"),
    SET_SYNC_PROTOCOL("SET SYNC PROTOCOL"),
    OTN_ELINE_LINK("OTN Eline Link"),
    PHYSICAL_CONNECTION("Physical Connection"),
    DARKFIBER_LINK("DarkFiber Link"),
    ASON_REVERSION("ASON Reversion to Nominal"),
    OTDR_CUSTOM_PROFILE("OTDR Profile"),
    SYNC("Node Management"),
    DF_OTDR_SCAN("DF OTDR Scan"),
    FULL_SYNC("Full"),
    NEPARAM_SYNC("NE Parameters"),
    CLUSTER_SYNC("NE Cluster"),
    EQUIPMENT_SYNC("Equipment"),
    PORT_SYNC("Ports"),
    ALARM_SYNC("Alarms"),
    INTERNALTL_SYNC("Internal Links"),
    PG_SYNC("Protection Groups"),
    CROSSCONNECTION_SYNC("Cross Connections"),
    SUBNETWORKCONNECTION_SYNC("Subnetwork Connections"),
    PATH_SYNC("Paths"),
    TXPARAM_SYNC("Transmission Parameters"),
    ASAP_SYNC("ASAPs"),
    ETHERNETPORT_SYNC("Ethernet Ports"),
    ENABLE_LLDP("Enable LLDP"),
    External_TL_Discovery("External TL"),
    NTSM_TIME_DISTRIBUTION_SERVICE("Time Distribution Service"),
    NTSM_FREQ_DISTRIBUTION_SERVICE("Frequency Distribution Service"),
    NTSM_SYNC("WStS Sync"),
    NTSM_DISCOVERY("WStS Discovery"),
    PING_NODE("Ping Node"),
    CREATE_NODE("Create Node"),
    MODIFY_NODE("Modify Node"),
    DELETE_NODE("Delete Node"),
    START_SUP("Start Supervision"),
    STOP_SUP("Stop Supervision"),
    PACK_PAIR("Pack Pair"),
    MODIFY_PM("Modify PM"),
    ESM_HEALTH_CHECK("ESM HEALTH CHECK"),
    ESM_HEALTH_CHECK_OAM("ESM HEALTH CHECK OAM TEST"),
    NES("Nes"),
    FAILED_SYNC("Synchronize Failed"),
    BROADCAST_DROP_POINT("Broadcast Drop Point"),
    SHAREDRISKGROUP("Shared Risk Group"),
    CORRELATE_PROFILE("Correlate Report Profile"),
    UNCORRELATE_PROFILE("UnCorrelate Report Profile"),
    NETWORK_TRANSFORMATION("Network Transformation"),
    REVERSIONGROUP("Reversion Control Group"),
    SYS_PREF("System Preference"),
    REMOTE_INVENTORY("Remote Inventory"),
    ZERO_TOUCH_PROVISIONING("Zero Touch Provisioning"),
    WSO_OADM_OMS_LINK("OADM-OADM OMS Link"),
    FF3_CONFIG("FF3 Mode Configuration"),
    DISABLE_LLDP("Disable LLDP"),
	GPC_ENGINE("Routing Engine"),
	SNCP("SNCP"),
	USER_PREF("User Preference"),
	WSO_MULTILAYER_ANALYSIS("MultiLayer Analysis"),
	CURRENT_ROUTE("Current Route"),
	AUTO_AlIGNMENT("Auto Alignment"),
	CP_SYNC("GMRE Alarms"),
	MP_SYNC("ManagedPlane Alarms");
    String text;

    OBJECT_TYPE(String text) {
        this.text = text;
    }

    public String getText() {
        return this.text;
    }   
}
public class TEST251 {
	public static void main(String[] args) {
    /*List<OBJECT_TYPE> list = new ArrayList<OBJECT_TYPE>();
    list.add(OBJECT_TYPE.ESM_ERP);
    list.add(OBJECT_TYPE.ESM_SERVICE);
    list.add(OBJECT_TYPE.MP_SYNC);
    List<OBJECT_TYPE> listotn = new ArrayList<OBJECT_TYPE>();
    listotn.add(OBJECT_TYPE.OTN_INFRASTRUCTURE);
    listotn.add(OBJECT_TYPE.OTN_PATH_SYNC);
    listotn.add(OBJECT_TYPE.OTN_SERVICE);
    listotn.add(OBJECT_TYPE.MP_SYNC);
    List<OBJECT_TYPE> listntsm = new ArrayList<>();
    listntsm.add(OBJECT_TYPE.NTSM_FREQ_DISTRIBUTION_SERVICE);
    listntsm.add(OBJECT_TYPE.NTSM_TIME_DISTRIBUTION_SERVICE);
    //listntsm.add(OBJECT_TYPE.ESM_ERP);
    String a = "fh";*/
    //List<OBJECT_TYPE> esmlist = list.stream().filter(e->!listotn.contains(e)).filter(e->!listntsm.contains(e)).collect(Collectors.toList());
    //System.out.println(esmlist);
     //esmlist.stream().map(Enum::ordinal).map(Integer::valueOf).sorted(Comparator.reverseOrder()).forEach(System.out::println);
    //System.out.println(a3);
    System.out.println();
	List<OBJECT_TYPE> allObjectType = new ArrayList<>();
    allObjectType.add(OBJECT_TYPE.ESM_ERP);
    allObjectType.add(OBJECT_TYPE.ESM_SERVICE);
    allObjectType.add(OBJECT_TYPE.ESM_PORT);
    allObjectType.add(OBJECT_TYPE.ESM_ERP_SERVICE);
    allObjectType.add(OBJECT_TYPE.ESM_LAG);
    allObjectType.add(OBJECT_TYPE.ESM_MCLAG);
    allObjectType.add(OBJECT_TYPE.ESM_OAM_TEST);
    allObjectType.add(OBJECT_TYPE.ESM_NETWORK);
    allObjectType.add(OBJECT_TYPE.ESM_OAM_TEST_CASE);
    allObjectType.add(OBJECT_TYPE.ESM_SYNC);
    allObjectType.add(OBJECT_TYPE.OTN_INFRASTRUCTURE);
    allObjectType.add(OBJECT_TYPE.OTN_SERVICE);
    allObjectType.add(OBJECT_TYPE.OTN_PATH_SYNC);
    allObjectType.add(OBJECT_TYPE.ESM_RMDDISCOVER);
    allObjectType.add(OBJECT_TYPE.ESM_RMD);
    allObjectType.add(OBJECT_TYPE.OTDR_SCAN);
    allObjectType.add(OBJECT_TYPE.ASON_NPA);
    allObjectType.add(OBJECT_TYPE.ASON_TELINK);
    allObjectType.add(OBJECT_TYPE.ASON_LINK);
    allObjectType.add(OBJECT_TYPE.ASON_SNC);
    allObjectType.add(OBJECT_TYPE.ASON_CTRPLANE);
    allObjectType.add(OBJECT_TYPE.ESM_MPLSTP_NPA);
    allObjectType.add(OBJECT_TYPE.ESM_MPLSTP_TUNNEL);
    allObjectType.add(OBJECT_TYPE.ESM_MPLSTP_NPA_PACK);
    allObjectType.add(OBJECT_TYPE.ESM_MPLSTP_CHANNEL);
    allObjectType.add(OBJECT_TYPE.ESM_QOS);
    allObjectType.add(OBJECT_TYPE.PHYSICAL_LINK);
    allObjectType.add(OBJECT_TYPE.LICENSE_MGMT);
    allObjectType.add(OBJECT_TYPE.CHANGE_NE_PASSWORD);
    allObjectType.add(OBJECT_TYPE.ESM_MUTIPORT_QOS);
    allObjectType.add(OBJECT_TYPE.PING_SWEEP);
    allObjectType.add(OBJECT_TYPE.ESM_SAT);
    allObjectType.add(OBJECT_TYPE.ESM_PACKET_SWITCH);
    allObjectType.add(OBJECT_TYPE.PM_BIN);
    allObjectType.add(OBJECT_TYPE.IMPORT_FIBER);
    allObjectType.add(OBJECT_TYPE.SET_TIME_ZONE);
    allObjectType.add(OBJECT_TYPE.GRI);
    allObjectType.add(OBJECT_TYPE.CURRENT_PM);
    allObjectType.add(OBJECT_TYPE.TCM);
    allObjectType.add(OBJECT_TYPE.CPM_TCA);
    allObjectType.add(OBJECT_TYPE.SET_SYNC_PROTOCOL);
    allObjectType.add(OBJECT_TYPE.OTN_ELINE_LINK);
    allObjectType.add(OBJECT_TYPE.PHYSICAL_CONNECTION);
    allObjectType.add(OBJECT_TYPE.DARKFIBER_LINK);
    allObjectType.add(OBJECT_TYPE.ASON_REVERSION);
    allObjectType.add(OBJECT_TYPE.OTDR_CUSTOM_PROFILE);
    allObjectType.add(OBJECT_TYPE.SYNC);
    allObjectType.add(OBJECT_TYPE.DF_OTDR_SCAN);
    allObjectType.add(OBJECT_TYPE.FULL_SYNC);
    allObjectType.add(OBJECT_TYPE.NEPARAM_SYNC);
    allObjectType.add(OBJECT_TYPE.CLUSTER_SYNC);
    allObjectType.add(OBJECT_TYPE.EQUIPMENT_SYNC);
    allObjectType.add(OBJECT_TYPE.PORT_SYNC);
    allObjectType.add(OBJECT_TYPE.ALARM_SYNC);
    allObjectType.add(OBJECT_TYPE.INTERNALTL_SYNC);
    allObjectType.add(OBJECT_TYPE.PG_SYNC);
    allObjectType.add(OBJECT_TYPE.CROSSCONNECTION_SYNC);
    allObjectType.add(OBJECT_TYPE.SUBNETWORKCONNECTION_SYNC);
    allObjectType.add(OBJECT_TYPE.PATH_SYNC);
    allObjectType.add(OBJECT_TYPE.TXPARAM_SYNC);
    allObjectType.add(OBJECT_TYPE.ASAP_SYNC);
    allObjectType.add(OBJECT_TYPE.ETHERNETPORT_SYNC);
    allObjectType.add(OBJECT_TYPE.ENABLE_LLDP);
    allObjectType.add(OBJECT_TYPE.External_TL_Discovery);
    allObjectType.add(OBJECT_TYPE.NTSM_TIME_DISTRIBUTION_SERVICE);
    allObjectType.add(OBJECT_TYPE.NTSM_FREQ_DISTRIBUTION_SERVICE);
    allObjectType.add(OBJECT_TYPE.NTSM_SYNC);
    allObjectType.add(OBJECT_TYPE.NTSM_DISCOVERY);
    allObjectType.add(OBJECT_TYPE.PING_NODE);
    allObjectType.add(OBJECT_TYPE.CREATE_NODE);
    allObjectType.add(OBJECT_TYPE.MODIFY_NODE);
    allObjectType.add(OBJECT_TYPE.DELETE_NODE);
    allObjectType.add(OBJECT_TYPE.START_SUP);
    allObjectType.add(OBJECT_TYPE.STOP_SUP);
    allObjectType.add(OBJECT_TYPE.PACK_PAIR);
    allObjectType.add(OBJECT_TYPE.MODIFY_PM);
    allObjectType.add(OBJECT_TYPE.ESM_HEALTH_CHECK);
    allObjectType.add(OBJECT_TYPE.ESM_HEALTH_CHECK_OAM);
    allObjectType.add(OBJECT_TYPE.NES);
    allObjectType.add(OBJECT_TYPE.FAILED_SYNC);
    allObjectType.add(OBJECT_TYPE.BROADCAST_DROP_POINT);
    allObjectType.add(OBJECT_TYPE.SHAREDRISKGROUP);
    allObjectType.add(OBJECT_TYPE.CORRELATE_PROFILE);
    allObjectType.add(OBJECT_TYPE.UNCORRELATE_PROFILE);
    allObjectType.add(OBJECT_TYPE.NETWORK_TRANSFORMATION);
    allObjectType.add(OBJECT_TYPE.REVERSIONGROUP);
    allObjectType.add(OBJECT_TYPE.SYS_PREF);
    allObjectType.add(OBJECT_TYPE.REMOTE_INVENTORY);
    allObjectType.add(OBJECT_TYPE.ZERO_TOUCH_PROVISIONING);
    allObjectType.add(OBJECT_TYPE.WSO_OADM_OMS_LINK);
    allObjectType.add(OBJECT_TYPE.FF3_CONFIG);
    allObjectType.add(OBJECT_TYPE.DISABLE_LLDP);
    allObjectType.add(OBJECT_TYPE.GPC_ENGINE);
	allObjectType.add(OBJECT_TYPE.SNCP);
	allObjectType.add(OBJECT_TYPE.USER_PREF);
	allObjectType.add(OBJECT_TYPE.WSO_MULTILAYER_ANALYSIS);
	allObjectType.add(OBJECT_TYPE.CURRENT_ROUTE);
	allObjectType.add(OBJECT_TYPE.AUTO_AlIGNMENT);
	allObjectType.add(OBJECT_TYPE.CP_SYNC);
	allObjectType.add(OBJECT_TYPE.MP_SYNC);
	allObjectType.stream().filter(a->a.ordinal()==4).forEach(System.out::println);
    
	}
}
