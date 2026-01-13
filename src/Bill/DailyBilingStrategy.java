package Bill;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.atomic.AtomicInteger;

import product.Vehicle;
import product.VehicleInventryManager;
import reservation.Reservation;

public class DailyBilingStrategy implements BillingStrategy{
	
	private VehicleInventryManager inventryManager;
	
	private AtomicInteger billIdGenerator = new AtomicInteger(2000);
	
	public DailyBilingStrategy(VehicleInventryManager manager) {
		this.inventryManager = manager;
	}

	@Override
	public Bill generateBill(Reservation reservation) {
		
		LocalDate from = reservation.getFrom();
		LocalDate to = reservation.getTo();
		
		long days = ChronoUnit.DAYS.between(from, to) + 1;
		Vehicle vehicle =  inventryManager.getVehicle(reservation.getVehicleId());
		 double cost = vehicle.getDailyRentalCOst();
		 
		 long totalcost = (long) (cost * days);
		 
		 return new Bill(billIdGenerator.getAndIncrement(), reservation.getId(),totalcost);
		
		
	}

}
