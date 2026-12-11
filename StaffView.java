package cinema.view;
import javax.swing.*;
import java.awt.*;

import cinema.model.User;

public class StaffView extends JFrame{

	    private User user;

	    public StaffView(User user) {

	        this.user = user;

	        setTitle("Cinema Ticket Booking System - Staff");
	        setSize(700, 500);
	        setLocationRelativeTo(null);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));

	        JLabel welcomeLabel =
	                new JLabel("Welcome, " + user.getName());

	        JButton movieButton =
	                new JButton("Add Movie");

	        JButton scheduleButton =
	                new JButton("Create Showtime Schedule");

	        JButton seatButton =
	                new JButton("Manage Seats");

	        JButton checkInButton =
	                new JButton("Ticket Check-in");
	        
	        movieButton.addActionListener(e->{
	        	new MovieView().setVisible(true);
	        });

	        panel.add(welcomeLabel);
	        panel.add(movieButton);
	        panel.add(scheduleButton);
	        panel.add(seatButton);
	        panel.add(checkInButton);

	        add(panel);
	    }

}
