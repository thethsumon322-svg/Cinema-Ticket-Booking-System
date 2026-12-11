package cinema.model;

public class Booking {

	    private int bookingID;
	    private String bookingDate;
	    private double totalAmount;
	    private String status;

	    public Booking() {
	    }

	    public Booking(int bookingID, String bookingDate,
	                   double totalAmount, String status) {

	        this.bookingID = bookingID;
	        this.bookingDate = bookingDate;
	        this.totalAmount = totalAmount;
	        this.status = status;
	    }

	    public int getBookingID() {
	        return bookingID;
	    }

	    public void setBookingID(int bookingID) {
	        this.bookingID = bookingID;
	    }

	    public String getBookingDate() {
	        return bookingDate;
	    }

	    public void setBookingDate(String bookingDate) {
	        this.bookingDate = bookingDate;
	    }

	    public double getTotalAmount() {
	        return totalAmount;
	    }

	    public void setTotalAmount(double totalAmount) {
	        this.totalAmount = totalAmount;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

}
