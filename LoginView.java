package cinema.view;
import javax.swing.*;
import java.awt.*;

import cinema.controller.LoginController;
import cinema.model.User;


public class LoginView extends JFrame{

	    private JTextField emailField;
	    private JPasswordField passwordField;

	    private LoginController loginController;

	    public LoginView() {

	        loginController = new LoginController();

	        setTitle("Cinema Ticket Booking System - Login");
	        setSize(450, 350);
	        setLocationRelativeTo(null);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
	        panel.setBorder(
	                BorderFactory.createEmptyBorder(40, 40, 40, 40)
	        );

	        panel.add(new JLabel("Email:"));
	        emailField = new JTextField();
	        panel.add(emailField);

	        panel.add(new JLabel("Password:"));
	        passwordField = new JPasswordField();
	        panel.add(passwordField);

	        JButton loginButton = new JButton("Login");
	        JButton registerButton = new JButton("Register");

	        panel.add(loginButton);
	        panel.add(registerButton);

	        add(panel);

	        loginButton.addActionListener(e -> login());

	        registerButton.addActionListener(e -> {
	            new RegisterView().setVisible(true);
	        });
	    }

	    private void login() {

	        String email = emailField.getText().trim();

	        String password =
	                new String(passwordField.getPassword());

	        if (email.isEmpty() || password.isEmpty()) {

	            JOptionPane.showMessageDialog(
	                    this,
	                    "Please enter email and password."
	            );

	            return;
	        }

	        User user=loginController.login(email, password);

	        if (user != null) {

	        	    JOptionPane.showMessageDialog(
	        	        this,
	        	        "Login successful!"
	        	    );

	        	    String role = user.getRole();

	        	    if (role.equalsIgnoreCase("CUSTOMER")) {

	        	        new CustomerView(user).setVisible(true);

	        	    } else if (role.equalsIgnoreCase("STAFF")) {

	        	        new StaffView(user).setVisible(true);

	        	    } else if (role.equalsIgnoreCase("ADMIN")) {

	        	        new AdministratorView(user).setVisible(true);

	        	    } else {

	        	        JOptionPane.showMessageDialog(
	        	            this,
	        	            "Unknown user role."
	        	        );

	        	        return;
	        	    }

	        	    dispose();
	        }
	    }

	    public static void main(String[] args) {

	        SwingUtilities.invokeLater(() -> {
	            new LoginView().setVisible(true);
	        });
	    }

}
