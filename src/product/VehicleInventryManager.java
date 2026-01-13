package product;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

import reservation.Reservation;
import reservation.ReservationReository;

public class VehicleInventryManager {
	
	private Map<Integer, Vehicle> vehicles = new HashMap<Integer, Vehicle>();
	private Map<Integer, List<Integer>>  reservationIds = new ConcurrentHashMap<>();
	private Map<Integer, ReentrantLock> locks = new ConcurrentHashMap<Integer, ReentrantLock>();
	private ReservationReository reservationReository;
	
	 public void setReservationRepository(ReservationReository reservationRepository) {
	        this.reservationReository = reservationRepository;
	    }


	
	
	private ReentrantLock getLock(int id) {
		locks.putIfAbsent(id, new ReentrantLock());
		return locks.get(id);
	}
	
	public void addVehicle(Vehicle vehicle) {
		vehicles.put(vehicle.getVehicleId(), vehicle);
		
	}
	
	public Vehicle getVehicle(int vehicleid) {
		return vehicles.get(vehicleid);
	}
	
	
	
	
	public boolean isAvailable(int vehicleId, LocalDate from, LocalDate to) {
		
		Vehicle vehicle = vehicles.get(vehicleId);
		
		if( vehicle == null || vehicle.getVehicleStatus() == VehicleStatus.MAINTENANCE) return false;
		
		
		List<Integer>  ids = reservationIds.get(vehicleId);
		
		if(ids == null || ids.isEmpty()) {
			return true;
		}
			 DateInterval dates = new DateInterval(from, to);

			
			for(int id : ids) {
				Reservation reservation = reservationReository.getReservationById(id).get();
				LocalDate fromD = reservation.getFrom();
				LocalDate toD = reservation.getTo();
				DateInterval dateInterval = new DateInterval(fromD, toD);
				if(dates.isOverLap(dateInterval)) {
					return false;
				}
				
				
			}
			
			return true;
			
			
		
	}
	
	public boolean reserve(int vehicleId, int reservationId, LocalDate from, LocalDate to) {
		
		 Vehicle vehicle = vehicles.get(vehicleId);
		
		 
		 DateInterval name = new DateInterval(from, to);
		 
		 ReentrantLock lock = getLock(vehicleId);
			lock.lock();

			try {
				if(!isAvailable(vehicleId, from, to)) {
					return false;
				}
					if(reservationIds.get(vehicleId) == null) {
						reservationIds.put(vehicleId, new ArrayList<Integer>());
					}
					reservationIds.get(vehicleId).add(reservationId);
					vehicle.setVehicleStatus(VehicleStatus.BOOKED);
					
					return true;
					
				
			}finally {
				lock.unlock();
			}
			
		 
		 }
	
	public void release(int vehicleId, int reservationId) {
		
		
		ReentrantLock lock =  getLock(vehicleId);
		lock.lock();

		try {
			
			 List<Integer> ids =  reservationIds.get(vehicleId);
			 if(ids != null) {
			 ids.remove(Integer.valueOf(reservationId));
			 }
			 
			 List<Integer> stillBooked =  reservationIds.get(vehicleId);
			 if(stillBooked == null || stillBooked.isEmpty()) {
				 vehicles.get(vehicleId).setVehicleStatus(VehicleStatus.AVAILABLE);
			 }

			 
			 
			}finally {
			lock.unlock();
		}
		
		
	}
	
	
	public List<Vehicle> getAvailableVehicle(VehicleType type, LocalDate from, LocalDate to){
		return vehicles.values().stream()
				.filter(v -> v.getVehicleType() == type)
				.filter(v -> isAvailable(v.getVehicleId(), from, to))
				.collect(Collectors.toList());
	}

}
