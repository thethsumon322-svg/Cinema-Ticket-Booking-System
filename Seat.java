package cinema.model;

public class Seat {

	    private int seatID;
	    private String seatNo;
	    private String seatType;
	    private String status;

	    public Seat() {
	    }

	    public Seat(int seatID, String seatNo, String seatType, String status) {
	        this.seatID = seatID;
	        this.seatNo = seatNo;
	        this.seatType = seatType;
	        this.status = status;
	    }

	    public int getSeatID() {
	        return seatID;
	    }

	    public void setSeatID(int seatID) {
	        this.seatID = seatID;
	    }

	    public String getSeatNo() {
	        return seatNo;
	    }

	    public void setSeatNo(String seatNo) {
	        this.seatNo = seatNo;
	    }

	    public String getSeatType() {
	        return seatType;
	    }

	    public void setSeatType(String seatType) {
	        this.seatType = seatType;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

}
