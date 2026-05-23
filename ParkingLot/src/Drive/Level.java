package Drive;

import java.util.*;

import vehiceltype.Vehicel;
import vehiceltype.VehicelType;

public class Level {
	private final int floor;
	private final List<ParkingSpot> parkingSpots;

	public Level(int floor, int numSpots) {
		this.floor = floor;
		this.parkingSpots = new ArrayList<>(numSpots);

		double spotsForBikes = 0.50;
		double spotsForCars = 0.40;

		int numBikes = (int) (numSpots * spotsForBikes);
		int numCars = (int) (numSpots * spotsForCars);

		for (int i = 1; i <= numBikes; i++) {
			parkingSpots.add(new ParkingSpot(i, VehicelType.MOTARCYCLE));
		}

		for (int i = numBikes + 1; i <= numBikes + numCars; i++) {
			parkingSpots.add(new ParkingSpot(i, VehicelType.CAR));
		}

		for (int i = numBikes + numCars + 1; i <= numSpots; i++) {
			parkingSpots.add(new ParkingSpot(i, VehicelType.TRUCK));
		}
	}

	synchronized public boolean ParkVehicel(Vehicel vehicel) {
		for (ParkingSpot spot : parkingSpots) {
			if (spot.isAvailable() && spot.getVehicelType() == vehicel.getVehicelType()) {
				spot.parkVehicel(vehicel);
				return true;
			}

		}
		return false;
	}

	synchronized public boolean UnParkVehicel(Vehicel vehicel) {
		for (ParkingSpot spot : parkingSpots) {
			if (!spot.isAvailable() && spot.getVehicel().equals(vehicel)) {
				spot.unparkVehicel();
				return true;
			}

		}
		return false;
	}

	public void displayAvailability() {
		System.out.println("Level " + floor + " Availability:");
		for (ParkingSpot spot : parkingSpots) {
			System.out.println("Spot " + spot.getSpotNumber() + ": "
					+ (spot.isAvailable() ? "Available For" : "Occupied By ") + " " + spot.getVehicelType());
		}
	}
}
