package com.ssn.collections;

import java.util.ArrayList;
import java.util.List;

import com.ssn.collections.objects.Area;
import com.ssn.collections.objects.Location;

public class ObjectsFactory {
	
	public static List<Location> createLocations(int numberOfLocations, String areaName) {
		
		List<Location> locations = new ArrayList<Location>();
		for (int i = 1; i <= numberOfLocations; i++) {
			locations.add(Location.of(i, areaName +  "_" + i, Area.of(areaName)));
		}
		return locations;
	}
	


}
