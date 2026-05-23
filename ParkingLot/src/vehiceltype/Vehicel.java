package vehiceltype;

public abstract class Vehicel {
	private String licensePlate;
	private VehicelType vehicelType;

	public Vehicel(String licensePlate, VehicelType vehicelType) {
		super();
		this.licensePlate = licensePlate;
		this.vehicelType = vehicelType;
	}

	public VehicelType getVehicelType() {
		return this.vehicelType;
	}
}
