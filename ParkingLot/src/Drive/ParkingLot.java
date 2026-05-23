package Drive;

import java.util.*;

import vehiceltype.Vehicel;

public class ParkingLot {
	private static ParkingLot parkingLot;
	private List<Level> levels;

	private ParkingLot() {
		this.levels = new ArrayList<>();
	}

	synchronized public static ParkingLot getInstance() {
		if (parkingLot == null) {
			parkingLot = new ParkingLot();
		}
		return parkingLot;
	}

	public void addLevel(Level level) {
		levels.add(level);
	}

	public boolean ParkVehicel(Vehicel vehicel) {
		for (Level level : levels) {
			if (level.ParkVehicel(vehicel)) {
				System.out.println("Vehicle parked successfully.");
				return true;
			}
		}
		System.out.println("Could not park vehicle.");
		return false;
	}

	public boolean UnParkVehicel(Vehicel vehicel) {
		for (Level level : levels) {
			if (level.UnParkVehicel(vehicel)) {
				System.out.println("Vehicle unparked successfully.");
				return true;
			}
		}
		return false;
	}

	public void displayAvailability() {
		for (Level level : levels) {
			level.displayAvailability();
		}
	}
}
