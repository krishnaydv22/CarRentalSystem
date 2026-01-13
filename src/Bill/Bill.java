package Bill;

import java.time.LocalDate;

import product.VehicleInventryManager;
import reservation.Reservation;
import reservation.ReservationService;

public class Bill {
	
	
	private int billId;
	private int reservationId;
	private double amountToPay;
	private boolean billPaid;
	
	public Bill(int billId, int reservationId, double amountToPay) {
		super();
		this.billId = billId;
		this.reservationId = reservationId;
		this.amountToPay = amountToPay;
		this.billPaid = false;
	}

	public int getBillId() {
		return billId;
	}

	public void setBillId(int billId) {
		this.billId = billId;
	}

	public int getReservationId() {
		return reservationId;
	}

	public void setReservationId(int reservationId) {
		this.reservationId = reservationId;
	}

	public double getAmountToPay() {
		return amountToPay;
	}

	public void setAmountToPay(double amountToPay) {
		this.amountToPay = amountToPay;
	}

	public boolean isBillPaid() {
		return billPaid;
	}

	public void setBillPaid(boolean billPaid) {
		this.billPaid = billPaid;
	}
	
	
	
	

	
	
	

}
