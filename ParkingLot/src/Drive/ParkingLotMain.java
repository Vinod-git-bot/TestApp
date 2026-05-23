package Drive;

import vehiceltype.Car;
import vehiceltype.MotarCycle;
import vehiceltype.Truck;
import vehiceltype.Vehicel;

public class ParkingLotMain extends Thread {
	public void run() {
		ParkingLot parkingLot = ParkingLot.getInstance();

		parkingLot.addLevel(new Level(1, 100));
		parkingLot.addLevel(new Level(2, 80));

		Vehicel car = new Car("MH12");
		Vehicel motarCycle = new MotarCycle("MH14");
		Vehicel truck = new Truck("MH16");

		// Park vehicles
		parkingLot.ParkVehicel(car);
		parkingLot.ParkVehicel(motarCycle);
		parkingLot.ParkVehicel(truck);

		// Display availability
		parkingLot.displayAvailability();

		// Unpark vehicle
		parkingLot.UnParkVehicel(car);

		// Display availability
		parkingLot.displayAvailability();
	}
}
