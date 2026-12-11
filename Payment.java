package cinema.model;

public class Payment {

	    private int paymentID;
	    private double amount;
	    private String paymentDate;
	    private String method;
	    private String status;

	    public Payment() {
	    }

	    public Payment(int paymentID, double amount,
	                   String paymentDate, String method,
	                   String status) {

	        this.paymentID = paymentID;
	        this.amount = amount;
	        this.paymentDate = paymentDate;
	        this.method = method;
	        this.status = status;
	    }

	    public int getPaymentID() {
	        return paymentID;
	    }

	    public void setPaymentID(int paymentID) {
	        this.paymentID = paymentID;
	    }

	    public double getAmount() {
	        return amount;
	    }

	    public void setAmount(double amount) {
	        this.amount = amount;
	    }

	    public String getPaymentDate() {
	        return paymentDate;
	    }

	    public void setPaymentDate(String paymentDate) {
	        this.paymentDate = paymentDate;
	    }

	    public String getMethod() {
	        return method;
	    }

	    public void setMethod(String method) {
	        this.method = method;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

}
