package cs2334s23project2;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class TripPoint {
	private double lat;
	private double lon;
	private int time;
	private static ArrayList<TripPoint> trip = new ArrayList<>();
	
	public TripPoint(int time, double lat, double lon){
		this.time = time;
		this.lat = lat;
		this.lon = lon;
	}
	public int getTime() {

		return time;
	}
	public double getLat() {
		return lat;
	}
	public double getLon() {
		return lon;
	}
	public static ArrayList<TripPoint> getTrip() {
		return new ArrayList<>(trip);
		
	}
	public static double haversineDistance(TripPoint a, TripPoint b) {
		
		final double R = 6371; // earth radius in km
		
		// Haversine formula used to find circle distance 
		// from two geographic coordinates
		
		double lat1Rad = Math.toRadians(a.getLat()); 
		double lon1Rad = Math.toRadians(a.getLon());
		double lat2Rad = Math.toRadians(b.getLat());
		double lon2Rad = Math.toRadians(b.getLon());
		
		double dLat = lat2Rad - lat1Rad;
		double dLon = lon2Rad - lon1Rad;
		
		double hav = Math.sin(dLat / 2) * Math.sin(dLat / 2)
				 + Math.cos(lat1Rad) * Math.cos(lat2Rad)
				 * Math.sin(dLon / 2) * Math.sin(dLon / 2);
		
		double c = 2 * Math.atan2(Math.sqrt(hav), Math.sqrt(1 - hav));
		
		return R * c;

		
		}
	public static double totalTime() {
		double first = trip.get(0).getTime();
		double last = trip.get(trip.size() - 1).getTime();
		
		return  (last - first) / 60.0;
		
	}
	public static double totalDistance( ) {
		double total = 0;
		for(int i = 0; i < trip.size() - 1; i++) {
			total += haversineDistance(trip.get(i),trip.get(i +1));
		}
		return total;
	}
	public static double avgSpeed(TripPoint a, TripPoint b) {
		double distance = haversineDistance(a, b);
		double time = Math.abs(a.getTime() - b.getTime()) / 60.0;
		return distance / time;
	}
	
	public static void readFile(String filename) throws IOException, FileNotFoundException {
		// make a File obj from filename
		trip.clear();
		
		File f = new File(filename);		
		Scanner s = new Scanner(f); 
		
		s.nextLine();
		
		while (s.hasNextLine()) {
			
			String line = s.nextLine();
			String [] parts = line.split(",");
			
			int time = Integer.parseInt(parts[0]);
			double lat = Double.parseDouble(parts[1]);
			double lon = Double.parseDouble(parts[2]);
			
			trip.add(new TripPoint(time, lat, lon));
			
		}
		s.close();
	}
	
}
