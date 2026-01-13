package Payment;

import java.time.LocalDate;

public class Payment {
	
	
	private final int paymentId;
	private final int billId;
	private final double amountToPay;
	private final LocalDate dateOfPay;
	private final PaymentMode paymentMode;
	
	public Payment(int paymentId, int billId, double amountToPay, LocalDate dateOfPay, PaymentMode paymentMode) {
		super();
		this.paymentId = paymentId;
		this.billId = billId;
		this.amountToPay = amountToPay;
		this.dateOfPay = dateOfPay;
		this.paymentMode = paymentMode;
	}

	public int getPaymentId() {
		return paymentId;
	}

	public int getBillId() {
		return billId;
	}

	public double getAmountToPay() {
		return amountToPay;
	}

	public LocalDate getDateOfPay() {
		return dateOfPay;
	}

	public PaymentMode getPaymentMode() {
		return paymentMode;
	}
	
	
	
	
	
	

}
