package reservation;

import java.time.LocalDate;

public class Reservation {
	
	private int id;
	private int vehicleId;
	private int userId;
	
	private LocalDate from;
	private LocalDate to;
	private ReservationType reservationType;
	private ReservationStatus reservationStatus;
	
	public Reservation(int vehicleId,int userId, LocalDate from, LocalDate to, ReservationType type) {
		this.vehicleId = vehicleId;
		this.userId = userId;
		this.from = from;
		this.to = to;
		this.reservationType = type;
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(int vehicleId) {
		this.vehicleId = vehicleId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public LocalDate getFrom() {
		return from;
	}

	public void setFrom(LocalDate from) {
		this.from = from;
	}

	public LocalDate getTo() {
		return to;
	}

	public void setTo(LocalDate to) {
		this.to = to;
	}

	public ReservationType getReservationType() {
		return reservationType;
	}

	public void setReservationType(ReservationType reservationType) {
		this.reservationType = reservationType;
	}

	public ReservationStatus getReservationStatus() {
		return reservationStatus;
	}

	public void setReservationStatus(ReservationStatus reservationStatus) {
		this.reservationStatus = reservationStatus;
	}

	
	
	
	

}
