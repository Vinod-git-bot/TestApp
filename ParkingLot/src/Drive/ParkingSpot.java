package Drive;

import vehiceltype.Vehicel;
import vehiceltype.VehicelType;

public class ParkingSpot {
	private int spotNumber;
	private VehicelType vehicelType;
	private Vehicel parkedVehicel;

	public ParkingSpot(int spotNumber, VehicelType vehicelType) {
		this.spotNumber = spotNumber;
		this.vehicelType = vehicelType;
	}

	public synchronized boolean isAvailable() {
		return parkedVehicel == null;
	}

	synchronized void parkVehicel(Vehicel vehicel) {
		if (isAvailable() && getVehicelType() == vehicel.getVehicelType()) {
			parkedVehicel = vehicel;
		} else {
			throw new IllegalArgumentException("Invalid vehicle type or spot already occupied.");
		}
	}

	synchronized void unparkVehicel() {
		parkedVehicel = null;
	}

	public int getSpotNumber() {
		return spotNumber;
	}

	public VehicelType getVehicelType() {
		return vehicelType;
	}

	public Vehicel getVehicel() {
		return parkedVehicel;
	}

}
