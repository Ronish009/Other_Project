package com.ron.inetpsa.stream;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

class RINGVertex {

	private long nodeId;
	private long vsId;
	private long eRingId;
	private long interConnectedId;
	private long subRingConfig;
	private long propagateTopoChange;
	
	private String ports;
	private boolean transparent;

	private boolean isVNE = false;
	
	public long getVsId() {
		return vsId;
	}

	public void setVsId(long vsId) {
		this.vsId = vsId;
	}

	public long getNodeId() {
		return nodeId;
	}

	public void setNodeId(long nodeId) {
		this.nodeId = nodeId;
	}

	public long geteRingId() {
        return eRingId;
    }

    public void seteRingId(long eRingId) {
        this.eRingId = eRingId;
    }

    public long getInterConnectedId() {
        return interConnectedId;
    }

    public void setInterConnectedId(long interConnectedId) {
        this.interConnectedId = interConnectedId;
    }

    public long getSubRingConfig() {
        return subRingConfig;
    }

    public void setSubRingConfig(long subRingConfig) {
        this.subRingConfig = subRingConfig;
    }

    public long getPropagateTopoChange() {
        return propagateTopoChange;
    }

    public void setPropagateTopoChange(long propagateTopoChange) {
        this.propagateTopoChange = propagateTopoChange;
    }


	public boolean isTransparent() {
        return transparent;
    }

    public void setTransparent(boolean transparent) {
        this.transparent = transparent;
    }

    public String getPorts() {
        return ports;
    }

    public void setPorts(String ports) {
        this.ports = ports;
    }

    @Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + (int) (vsId ^ (vsId >>> 32));
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}			
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RINGVertex other = (RINGVertex) obj;
		if ( vsId != other.vsId )
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "RINGVertex [nodeId=" + nodeId + ", vsId=" + vsId + ", eRingId=" + eRingId + ", interConnectedId="
				+ interConnectedId + ", subRingConfig=" + subRingConfig + ", propagateTopoChange=" + propagateTopoChange
				+ ", ports=" + ports + ", transparent=" + transparent + ", isVNE=" + isVNE + "]";
	}


}


public class Test456 {

	public static void main(String[] args) {
		RINGVertex r1 = new RINGVertex();
		r1.setVsId(137);
		r1.setPorts("T24PS1-1-3-M1");
		RINGVertex r2 = new RINGVertex();
		r2.setVsId(138);
		r2.setPorts("T24PS1-1-3-M4");
		Set<RINGVertex> set1 =new HashSet<RINGVertex>();
		set1.add(r1);
		set1.add(r2);

		//int r5 = Integer.parseInt(String.valueOf(r1.getPorts().split("-")[3].charAt(1)));
		//int r6 = Integer.parseInt(String.valueOf(r2.getPorts().split("-")[3].charAt(1)));
		//System.out.println(r6);
		//System.out.println(r5);
		//System.out.println(r5.compareTo(r6));
		Comparator<RINGVertex> c1 = (a,b)->Integer.parseInt(String.valueOf(a.getPorts().split("-")[3].charAt(1)))<Integer.parseInt(String.valueOf(b.getPorts().split("-")[3].charAt(1)))?-1:Integer.parseInt(String.valueOf(a.getPorts().split("-")[3].charAt(1)))>Integer.parseInt(String.valueOf(b.getPorts().split("-")[3].charAt(1)))?1:0;
		Comparator<RINGVertex> c2 =  (a,b)->a.getVsId()>b.getVsId()?-1:a.getVsId()<b.getVsId()?1:0;
		Set<RINGVertex> set2 = new TreeSet<RINGVertex>(c2);
		set2.addAll(set1);
		set1.forEach(a->System.out.println(a));
		System.out.println("===========================");
		set2.forEach(a->System.out.println(a));
		String r65 = "RonishM4CD";
		System.out.println(r65.contains("M4"));
	
	
	}
}
