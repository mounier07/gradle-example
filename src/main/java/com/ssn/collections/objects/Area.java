package com.ssn.collections.objects;

import java.util.HashMap;
import java.util.Map;

public class Area {
	
	public final static String HIGH_BAY = "HB";
	public final static String MANUAL_PICKING = "MP";
	
	private static final Map<String, Area> CACHE = new HashMap<>();
	
	private Area(String name) {
		this.name = name;
	}
	
	private String name;
	

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public static Area of(String name) {
		if (!CACHE.containsKey(name)) {
			CACHE.put(name, new Area(name));
		}
		return CACHE.get(name);
	}

}
