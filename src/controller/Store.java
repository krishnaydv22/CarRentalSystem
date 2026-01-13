package controller;

import java.time.LocalDate;
import java.util.List;

import Bill.Bill;
import Bill.BillManager;
import Bill.BillingStrategy;
import Bill.DailyBilingStrategy;
import Payment.Payment;
import Payment.PaymentService;
import Payment.PaymentStrategy;
import Payment.UPIPaymentStrategy;
import product.Vehicle;
import product.VehicleInventryManager;
import product.VehicleType;
import reservation.Reservation;
import reservation.ReservationService;
import reservation.ReservationType;
import user.User;

public class Store {
	
	private int storeId;
	private Location location;
	
	private VehicleInventryManager inverManager;
	private ReservationService reservationService;
	private PaymentService paymentService;
	private BillManager billManager;
	
	
	public Store(int storeId, Location location) {
		this.storeId = storeId;
		this.location = location;
		
		this.inverManager = new VehicleInventryManager();
		this.billManager = new BillManager(new DailyBilingStrategy(inverManager));
		this.reservationService = new ReservationService(inverManager);
		this.paymentService= new PaymentService(new UPIPaymentStrategy());
	}
	
	
	public List<Vehicle> getAvailableVehicles(VehicleType type, LocalDate from, LocalDate to){
		return inverManager.getAvailableVehicle(type, from, to);
	}
	
	
	// ----------create
	public Reservation createResrvation(int vehicleId, User user, LocalDate from, LocalDate to, ReservationType type) {
		return reservationService.createReservation(vehicleId, user, from, to, type);
	}
	
	
	//-------------update
	public void cancelReservation(int reservationId) {
		reservationService.cancelResevation(reservationId);
	}
	
	 public void startTrip(int reservationId) {
		 reservationService.startTrip(reservationId);
	    }

	    public void submitVehicle(int reservationId) {
	    	reservationService.submitVehice(reservationId);
	    }
	    
	    //-----------Billing & payment
	    
	    public Bill generateBill(int reservationId, BillingStrategy strategy) {
	    	Reservation r = reservationService.findById(reservationId).orElseThrow( () -> new RuntimeException("Reservation not found"));
	    	billManager.setBillingStrategy(strategy);
	    	return billManager.generateBill(r);
	    }
	    
	    public Payment makePayement(Bill bill, PaymentStrategy strategy) {
	    	
	    	paymentService.setPaymentStrategy(strategy);
	    	Payment payment =  paymentService.processPayment(bill);
	    	if(!bill.isBillPaid()) {
	            throw new RuntimeException("Payment failed");


	    	}
	    	
	    	return payment;
	    	
	    }
	    
	    public int getStoreId() {
	    	return this.storeId;
	    }
	    
	    public VehicleInventryManager getInventry() {
	    	return this.inverManager;
	    }
	    
	    
	    
	    

	
	
	
	
	

}
