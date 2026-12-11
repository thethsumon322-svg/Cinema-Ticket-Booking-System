package cinema.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import cinema.model.User;
import cinema.util.DatabaseConnection;

public class UserDAO {

	    public boolean registerUser(User user) {

	        String sql = "INSERT INTO users (name, phone, email, password, role) VALUES (?, ?, ?, ?, ?)";

	        try (Connection connection = DatabaseConnection.getConnection();
	             PreparedStatement statement = connection.prepareStatement(sql)) {

	            statement.setString(1, user.getName());
	            statement.setString(2, user.getPhone());
	            statement.setString(3, user.getEmail());
	            statement.setString(4, user.getPassword());
	            statement.setString(5, user.getRole());

	            int result = statement.executeUpdate();

	            return result > 0;

	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	    
	    public User loginUser(String email, String password) {

	        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";

	        try (Connection connection = DatabaseConnection.getConnection();
	             PreparedStatement statement = connection.prepareStatement(sql)) {

	            statement.setString(1, email);
	            statement.setString(2, password);

	            ResultSet result = statement.executeQuery();

	            if (result.next()) {

	                User user = new User();
  
	                user.setUserID(result.getInt("userID"));
	                user.setName(result.getString("name"));
	                user.setPhone(result.getString("phone"));
	                user.setEmail(result.getString("email"));
	                user.setPassword(result.getString("password"));
	                user.setRole(result.getString("role"));

	                return user;
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        return null;
	    }

}
