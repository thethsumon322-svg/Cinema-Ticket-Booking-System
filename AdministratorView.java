package cinema.view;
import javax.swing.*;
import java.awt.*;

import cinema.model.User;

public class AdministratorView extends JFrame{

	    private User user;

	    public AdministratorView(User user) {

	        this.user = user;

	        setTitle("Cinema Ticket Booking System - Administrator");
	        setSize(700, 500);
	        setLocationRelativeTo(null);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));

	        JLabel welcomeLabel =
	                new JLabel("Welcome, " + user.getName());

	        JButton registerButton =
	                new JButton("Register User");

	        JButton deleteButton =
	                new JButton("Delete User");

	        JButton reportButton =
	                new JButton("View Sales Reports");

	        JButton settingsButton =
	                new JButton("System Settings");

	        panel.add(welcomeLabel);
	        panel.add(registerButton);
	        panel.add(deleteButton);
	        panel.add(reportButton);
	        panel.add(settingsButton);

	        add(panel);
	    }

}
