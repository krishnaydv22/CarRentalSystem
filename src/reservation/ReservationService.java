package reservation;

import java.time.LocalDate;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;


import product.VehicleInventryManager;
import user.User;

public class ReservationService {
	
	private VehicleInventryManager vehicleInventryManager;
	
	private ReservationReository reservationReository;
	
	public ReservationService(VehicleInventryManager inventry) {
		this.reservationReository = new ReservationReository();
		this.vehicleInventryManager = inventry;
		this.vehicleInventryManager.setReservationRepository(this.reservationReository);
		
		
	}
	
	
	public Optional<Reservation> findById(int reservationId){
		return reservationReository.getReservationById(reservationId);
	}
	
	
	
	
	public Reservation createReservation(int vehicleId, User user, LocalDate from, LocalDate to, ReservationType type){
		
		
		
		final AtomicInteger reservationIdGenerator  = new AtomicInteger(2000);
		
		 int reservationId = reservationIdGenerator.getAndIncrement();
		boolean reserve = vehicleInventryManager.reserve(vehicleId,reservationId , from, to); //booked

		 

		if(!reserve) {
			throw new RuntimeException("Vehicle not available for selected dates");
		}
		
			Reservation reservation = new Reservation(vehicleId, user.getUserId(), from, to, type);
			reservation.setId(reservationId);
			reservationReository.save(reservation);
			return reservation;
		
		
	}
	
	public void cancelResevation(int reservationId) {
		 Optional<Reservation> r = reservationReository.getReservationById(reservationId);
		  Reservation reservation = r.get();
		  reservation.setReservationStatus(ReservationStatus.CANCELLED);
		  
		  vehicleInventryManager.release(reservation.getVehicleId(), reservationId);
		  reservationReository.remove(reservationId);
		
		
	}
	
	public void startTrip(int reservationId) {
		 Reservation r = reservationReository.getReservationById(reservationId)
				    .orElseThrow(() -> new RuntimeException("reservation not found"));
				    
				    r.setReservationStatus(ReservationStatus.IN_PROGRESS);
				    
  }
	
	public void submitVehice(int reservationId) {
		
		System.out.println("test");
		 Reservation r = reservationReository.getReservationById(reservationId)
				    .orElseThrow(() -> new RuntimeException("reservation not found"));
		 
		 r.setReservationStatus(ReservationStatus.COMPLETED);
			System.out.println(r.getReservationStatus());

		 
		 vehicleInventryManager.release(r.getVehicleId(), reservationId);
		
	}
	
	public void remove(int reservationId) {
		reservationReository.remove(reservationId);
	}
	
	
	
	
	
	
	

}
