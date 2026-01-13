package Bill;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import reservation.Reservation;

public class BillManager {
	
	private BillingStrategy billingStrategy;
	
	public BillManager(BillingStrategy billStrategy) {
		this.billingStrategy = billStrategy;
		
	}
	private Map<Integer, Bill> bills = new ConcurrentHashMap<Integer, Bill>();

	
	public Bill generateBill(Reservation reservation) {
		
		 Bill bill = billingStrategy.generateBill(reservation);
		 bills.put(bill.getBillId(), bill);
		 
		 return bill;
	}
	
	 public Optional<Bill> getBill(int billId) {
	        return Optional.ofNullable(bills.get(billId));
	    }

	    public void setBillingStrategy(BillingStrategy billingStrategy) {
	        this.billingStrategy = billingStrategy;
	    }

	
	

}
