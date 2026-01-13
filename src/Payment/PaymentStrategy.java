package Payment;

import Bill.Bill;

public interface PaymentStrategy {
	
	Payment processPayment(Bill bill);

}
