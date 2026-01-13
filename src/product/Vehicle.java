package product;

public class Vehicle {
	private final int vehicleId;
	private final String vehicleNumber;
	private VehicleType vehicleType;
	private volatile VehicleStatus vehicleStatus;
	private double dailyRentalCOst;
	
	public Vehicle(int vehicleId, String vehicleNumber, VehicleType type) {
		
		this.vehicleId = vehicleId;
		this.vehicleNumber = vehicleNumber;
		this.vehicleType = type;
		this.vehicleStatus = vehicleStatus.AVAILABLE;
		
	}
	
	
	public VehicleType getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(VehicleType vehicleType) {
		this.vehicleType = vehicleType;
	}

	public VehicleStatus getVehicleStatus() {
		return vehicleStatus;
	}

	public void setVehicleStatus(VehicleStatus vehicleStatus) {
		this.vehicleStatus = vehicleStatus;
	}

	public double getDailyRentalCOst() {
		return dailyRentalCOst;
	}

	public void setDailyRentalCOst(double dailyRentalCOst) {
		this.dailyRentalCOst = dailyRentalCOst;
	}

	public int getVehicleId() {
		return vehicleId;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	
	

}
