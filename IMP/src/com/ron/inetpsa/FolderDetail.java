package com.ron.inetpsa;

public class FolderDetail {
	Integer id;
	Integer folderId;
	Integer parent;
	String path;
	String name;
	String key;
	Boolean folder;
	String owner;
	String isUserFolder;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getFolderId() {
		return folderId;
	}
	public void setFolderId(Integer folderId) {
		this.folderId = folderId;
	}
	public Integer getParent() {
		return parent;
	}
	public void setParent(Integer parent) {
		this.parent = parent;
	}
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	public Boolean getFolder() {
		return folder;
	}
	public void setFolder(Boolean folder) {
		this.folder = folder;
	}
	public String getOwner() {
		return owner;
	}
	public void setOwner(String owner) {
		this.owner = owner;
	}
	public String getIsUserFolder() {
		return isUserFolder;
	}
	public void setIsUserFolder(String isUserFolder) {
		this.isUserFolder = isUserFolder;
	}
	public FolderDetail(Integer id, Integer folderId, Integer parent, String path, String name, String key, Boolean folder,
			String owner, String isUserFolder) {
		super();
		this.id = id;
		this.folderId = folderId;
		this.parent = parent;
		this.path = path;
		this.name = name;
		this.key = key;
		this.folder = folder;
		this.owner = owner;
		this.isUserFolder = isUserFolder;
	}
	@Override
	public String toString() {
		return "FolderDetail [id=" + id + ", folderId=" + folderId + ", parent=" + parent + ", path=" + path + ", name="
				+ name + ", key=" + key + ", folder=" + folder + ", owner=" + owner + ", isUserFolder=" + isUserFolder
				+ "]";
	}
	public FolderDetail() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
