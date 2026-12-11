package cinema.model;

public class Schedule {

	    private int scheduleID;
	    private String date;
	    private String startTime;
	    private String endTime;
	    private double price;

	    public Schedule() {
	    }

	    public Schedule(int scheduleID, String date, String startTime,
	                    String endTime, double price) {

	        this.scheduleID = scheduleID;
	        this.date = date;
	        this.startTime = startTime;
	        this.endTime = endTime;
	        this.price = price;
	    }

	    public int getScheduleID() {
	        return scheduleID;
	    }

	    public void setScheduleID(int scheduleID) {
	        this.scheduleID = scheduleID;
	    }

	    public String getDate() {
	        return date;
	    }

	    public void setDate(String date) {
	        this.date = date;
	    }

	    public String getStartTime() {
	        return startTime;
	    }

	    public void setStartTime(String startTime) {
	        this.startTime = startTime;
	    }

	    public String getEndTime() {
	        return endTime;
	    }

	    public void setEndTime(String endTime) {
	        this.endTime = endTime;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public void setPrice(double price) {
	        this.price = price;
	    }

}
