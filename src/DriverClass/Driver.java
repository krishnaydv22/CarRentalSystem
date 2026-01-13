package DriverClass;

import java.time.LocalDate;

import Bill.Bill;
import Bill.DailyBilingStrategy;
import Payment.Payment;
import Payment.PaymentStrategy;
import Payment.UPIPaymentStrategy;
import controller.Location;
import controller.Store;
import controller.VehicleRentalSystem;
import product.Vehicle;
import product.VehicleType;
import reservation.Reservation;
import reservation.ReservationType;
import user.User;

public class Driver {
	public static void main(String[] args) {
		 Location store1Location = new Location(
	                45,
	                "Area1",
	                "City1",
	                "State1",
	                "India",
	                12345
	        );

		
		VehicleRentalSystem vrs = new VehicleRentalSystem();
		
		Store store1 = new Store(1, store1Location);
		
		vrs.addStore(store1);
		
		  User user1 = new User(801, "SJ", "DL2022GDG556690");
	        User user2 = new User(802, "DJ", "DL2017DHW9090765231");
	        vrs.addUser(user1);
	        vrs.addUser(user2);
	        
	       Vehicle vehicle1 = new Vehicle(1, "DL1234", VehicleType.FOUR_WHEELER);
	       vehicle1.setDailyRentalCOst(1100);
	       Vehicle vehicle2 = new Vehicle(2, "DL5678", VehicleType.FOUR_WHEELER);
	       vehicle1.setDailyRentalCOst(1400);
	       store1.getInventry().addVehicle(vehicle1);
	       store1.getInventry().addVehicle(vehicle2);
	       
	       
	       // select store and search vehicle
	       Store selectedStore = vrs.getStore(1);
	       
	       LocalDate from = LocalDate.of(2025, 12, 5);
	        LocalDate toDate   = LocalDate.of(2025, 12, 7);
	        
	        System.out.println("Avaialbe vehicles from " + from +" to " + toDate);
	        
	        for(Vehicle v : selectedStore.getAvailableVehicles(VehicleType.FOUR_WHEELER, from, toDate) ) {
	        	
	            System.out.println(" - " + v.getVehicleId() + ": " + v.getVehicleType());


	         }
	        
	        // select vehicle & book
	        
	       System.out.println("createing reservation ....");
	        Reservation r =  selectedStore.createResrvation(1, user1, from, toDate, ReservationType.DAILY);
	        
	        System.out.println("reservation created with id " + r.getId());
	        
	        // start vehicle
	        
	        System.out.println("string trip ..");
	        selectedStore.startTrip(r.getId());
	        
	        System.out.println("submitting vehicle ..");
	        selectedStore.submitVehicle(r.getId());
	        
	        System.out.println("submitted vehicle..");
	        
	        System.out.println("generating Bill..");
	         Bill bill = selectedStore.generateBill(r.getId(), new DailyBilingStrategy(selectedStore.getInventry()));
	         
	         System.out.println("making payment ... ");
	         
	         Payment payment = selectedStore.makePayement(bill, new UPIPaymentStrategy());
	         
	         System.out.println("\n===== PAYMENT RECEIPT =====");
	         System.out.println("Payment ID: " + payment.getPaymentId());
	         System.out.println("Paid Amount: " + payment.getAmountToPay());
	         System.out.println("Payment Mode: " + payment.getPaymentMode());
	         System.out.println("Payment Date: " + payment.getDateOfPay());
	         System.out.println("============================");

	        
	        
	        
	        
	        
	        
	        


	       
	       
	       
	       

	       
	        
	        
	      

		
	}

}
