package com.DSInterviewQuestions;

import java.util.HashMap;
import java.util.Map;

public class FindItineraryFromTickets {
	/**
	 * Find Itinerary from Tickets Input 
	 * "Chennai" -> "Bengaluru" 
	 * "Mumbai" ->"Delhi"
	 * "Goa" -> "Chennai" 
	 * "Delhi" -> "Goa"
	 * 
	 * output: Mumbai->Delhi->goa->chennai->Bengaluru
	 **/
	public static void main(String[] args) {
		HashMap<String, String> map = new HashMap<String, String>(
				Map.of("Chennai", "Bengaluru", "Mumbai", "Delhi", "Goa", "Chennai", "Delhi", "Goa"));
		findItineraryFromTickets(map);
	}

	private static void findItineraryFromTickets(HashMap<String, String> map) {
		var startPoint = "";
		var values = map.values();
		//Find Start Point
		for(var key : map.keySet()) {
			if(!values.contains(key)) {
				startPoint = key;
				break;
			}
		}
		
		//Print Itenary
		while(map.containsKey(startPoint)) {
			System.out.print(startPoint +"=>");
			startPoint = map.get(startPoint);
		}
		System.out.print(startPoint+"=>END\n");
	}

}
