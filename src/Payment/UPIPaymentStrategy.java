package Payment;

import java.util.concurrent.atomic.AtomicInteger;
import java.time.*;

import Bill.Bill;

public class UPIPaymentStrategy implements PaymentStrategy{
	
	private AtomicInteger idGenerator = new AtomicInteger(3000);

	@Override
	public Payment processPayment(Bill bill) {
		
		double  amoutToPay =bill.getAmountToPay();
		
		Payment payment = new Payment(idGenerator.getAndIncrement(), bill.getBillId(), amoutToPay, LocalDate.now(),PaymentMode.UPI);
		bill.setBillPaid(true);
	    
		
		return payment;
	}

}
