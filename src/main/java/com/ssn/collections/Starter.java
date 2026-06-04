package com.ssn.collections;

import java.util.List;

import com.ssn.collections.objects.Area;
import com.ssn.collections.objects.Location;

public class Starter {

	public static void main(String[] args) {
		List<Location> highBayLocations = ObjectsFactory.createLocations(10_000_000, Area.HIGH_BAY);
//		List<Location> manualPickingLocations = ObjectsFactory.createLocations(1000, Area.MANUAL_PICKING);
		
//		for (Location location : highBayLocations) {
//			System.out.println("Location " + location.getName() + " exists in the list");
//			System.out.println("Location " + location.getName() + " belongs to Area id " + location.getArea().getName());
//		}
//		
//		System.out.println("###############################################################" );
//		
//		
//		for (Location location : manualPickingLocations) {
//			System.out.println("Location " + location.getName() + " exists in the list");
//			System.out.println("Location " + location.getName() + " belongs to Area id " + location.getArea().getName());
//		}
		
		
		// Stream
		
		// filter
//		List<Location> oddHighBayLocationsAsStream = highBayLocations.stream().filter(n -> (n.getId() % 2 == 0)).toList();
//		oddHighBayLocationsAsStream.forEach(l -> System.out.println(l.getName()));
		
		// map
		List<Integer> locationsId = highBayLocations.parallelStream().map(l -> l.getId()).toList();
		locationsId.forEach(l -> System.out.println(l.intValue()));
		
		
	}

}
