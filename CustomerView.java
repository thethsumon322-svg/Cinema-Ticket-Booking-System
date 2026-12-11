package cinema.view;

import javax.swing.*;
import java.awt.*;

import cinema.model.User;

public class CustomerView extends JFrame{

	    private User user;

	    public CustomerView(User user) {

	        this.user = user;

	        setTitle("Cinema Ticket Booking System - Customer");
	        setSize(700, 500);
	        setLocationRelativeTo(null);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));

	        JLabel welcomeLabel =
	                new JLabel("Welcome, " + user.getName());

	        JButton movieButton =
	                new JButton("View Movies");

	        JButton bookingButton =
	                new JButton("Book Tickets");

	        JButton paymentButton =
	                new JButton("Process Payment");

	        JButton cancelButton =
	                new JButton("Cancel Booking");

	        JButton ticketButton =
	                new JButton("View Ticket");

	        panel.add(welcomeLabel);
	        panel.add(movieButton);
	        panel.add(bookingButton);
	        panel.add(paymentButton);
	        panel.add(cancelButton);
	        panel.add(ticketButton);

	        add(panel);
	    }

}
