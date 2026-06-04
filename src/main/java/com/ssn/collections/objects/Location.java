package com.ssn.collections.objects;

public class Location {
	
	private int id;
	private String name;
	private Area area;
	
	private Location() {
	
	}
	
	private Location(int id, String name, Area area) {
		this.id = id;
		this.name = name;
		this.area = area;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Area getArea() {
		return area;
	}
	public void setArea(Area area) {
		this.area = area;
	}
	
	public static Location of(int id, String name, Area area) {
		return new Location(id, name, area);
	}


}
