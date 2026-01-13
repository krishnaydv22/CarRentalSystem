package reservation;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class ReservationReository {
	
	private Map<Integer, Reservation> map = new ConcurrentHashMap<Integer, Reservation>();
	
	//save
	public void save(Reservation reservation) {
		map.put(reservation.getId(), reservation);
	}
	
	//get
	public Optional<Reservation> getReservationById(int reservationId) {
		return Optional.ofNullable(map.get(reservationId));
	}
	
	//delete
	public void remove(int reservationId) {
		map.remove(reservationId);
	}
	
	
	

}
