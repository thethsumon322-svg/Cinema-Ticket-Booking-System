package cinema.model;

public class Ticket {

	    private int ticketID;
	    private String qrCode;
	    private String issueDate;
	    private String status;

	    public Ticket() {
	    }

	    public Ticket(int ticketID, String qrCode,
	                  String issueDate, String status) {

	        this.ticketID = ticketID;
	        this.qrCode = qrCode;
	        this.issueDate = issueDate;
	        this.status = status;
	    }

	    public int getTicketID() {
	        return ticketID;
	    }

	    public void setTicketID(int ticketID) {
	        this.ticketID = ticketID;
	    }

	    public String getQrCode() {
	        return qrCode;
	    }

	    public void setQrCode(String qrCode) {
	        this.qrCode = qrCode;
	    }

	    public String getIssueDate() {
	        return issueDate;
	    }

	    public void setIssueDate(String issueDate) {
	        this.issueDate = issueDate;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

}
