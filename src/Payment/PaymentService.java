package Payment;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import Bill.Bill;

public class PaymentService {
	
	private Map<Integer, Payment> payments = new ConcurrentHashMap<Integer, Payment>();
	
	private PaymentStrategy paymentStrategy;
	
	public PaymentService(PaymentStrategy paymentStrategy) {
		this.paymentStrategy = paymentStrategy;
	}
	
	
	public Payment processPayment(Bill bill) {
		
		Payment payment =  paymentStrategy.processPayment(bill);
		payments.put(payment.getPaymentId(), payment);
		
		return payment;
		
		
		
	}
	
	public Payment getPaymentById(int id) {
		
		return payments.get(id);
	}
	
	  public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
	        this.paymentStrategy = paymentStrategy;
	    }


}
