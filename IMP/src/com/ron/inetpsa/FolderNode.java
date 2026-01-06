package com.ron.inetpsa;

import java.util.ArrayList;
import java.util.List;

public class FolderNode implements Node{
	private String id;
    /** The label. */
    private String label;
    /** The children. */
    private List<Node> children = new ArrayList<Node>(2);

	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getLabel() {
		return label;
	}
	public void setLabel(String label) {
		this.label = label;
	}
	public List<Node> getChildren() {
		return children;
	}
	public void setChildren(List<Node> children) {
		this.children = children;
	}

	@Override
	public String toString() {
		return "FolderNode [id=" + id + ", label=" + label + ", children=" + children + "]";
	}
	public FolderNode(String id, String label) {
		super();
		this.id = id;
		this.label = label;
	}


}

