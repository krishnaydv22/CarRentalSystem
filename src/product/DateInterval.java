package product;

import java.time.LocalDate;

public class DateInterval {
	
	private LocalDate from;
	

	private LocalDate to;
	
	public DateInterval(LocalDate from, LocalDate to) {
		this.from = from;
		this.to = to;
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
	
	public boolean isOverLap(DateInterval other) {
		return !(this.to.isBefore(other.from) || this.from.isAfter(other.to));
	}
	
	

}
