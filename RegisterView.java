package cinema.view;
import javax.swing.*;
import java.awt.*;

import cinema.controller.UserController;

public class RegisterView extends JFrame{

	    private JTextField nameField;
	    private JTextField phoneField;
	    private JTextField emailField;
	    private JPasswordField passwordField;
	    private JComboBox<String>roleComboBox; 
	    private UserController userController;

	    public RegisterView() {

	        userController = new UserController();

	        setTitle("Cinema Booking System - Register");
	        setSize(450, 400);
	        setLocationRelativeTo(null);
	        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

	        JPanel panel = new JPanel();
	        panel.setLayout(new GridLayout(6, 2, 10, 10));
	        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

	        JLabel nameLabel = new JLabel("Name:");
	        JLabel phoneLabel = new JLabel("Phone:");
	        JLabel emailLabel = new JLabel("Email:");
	        JLabel passwordLabel = new JLabel("Password");

	        nameField = new JTextField();
	        phoneField = new JTextField();
	        emailField = new JTextField();
	        passwordField =new JPasswordField();

	        JButton registerButton = new JButton("Register");
	        JButton backButton = new JButton("Back");

	        panel.add(nameLabel);
	        panel.add(nameField);

	        panel.add(phoneLabel);
	        panel.add(phoneField);

	        panel.add(emailLabel);
	        panel.add(emailField);
	        
	        panel.add(passwordLabel);
	        panel.add(passwordField);
	        
	        panel.add(new JLabel("Role:"));
	        
	        String[] role= {
	        		"CUSTOMER",
	        		"STAFF",
	        		"ADMIN"
	        };
	        
	        roleComboBox=new JComboBox<>(role);
	        panel.add(roleComboBox);

	        panel.add(registerButton);
	        panel.add(backButton);

	        add(panel);

	        registerButton.addActionListener(e -> registerUser());

	        backButton.addActionListener(e -> dispose());
	    }

	    private void registerUser() {

	        String name = nameField.getText().trim();
	        String phone = phoneField.getText().trim();
	        String email = emailField.getText().trim();
	        String password = new String(passwordField.getPassword());
	        String role= roleComboBox.getSelectedItem().toString();
	        
	        
	        if (name.isEmpty()||phone.isEmpty()||email.isEmpty()||password.isEmpty()) {

	            JOptionPane.showMessageDialog(
	                    this,
	                    "Please fill in all fields."
	            );

	            return;
	        }

	        boolean success =
	                userController.registerUser(name, phone, email, password, role);

	        if (success) {

	            JOptionPane.showMessageDialog(
	                    this,
	                    "Registration successful!"
	            );

	            nameField.setText("");
	            phoneField.setText("");
	            emailField.setText("");
	            passwordField.setText("");
	            roleComboBox.setSelectedIndex(0);
	            

	        } else {

	            JOptionPane.showMessageDialog(
	                    this,
	                    "Registration failed."
	            );
	        }
	    }

	    public static void main(String[] args) {

	        SwingUtilities.invokeLater(() -> {
	            new RegisterView().setVisible(true);
	        });
	    }

}
