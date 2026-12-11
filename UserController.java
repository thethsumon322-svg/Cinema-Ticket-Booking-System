package cinema.controller;
import cinema.dao.UserDAO;
import cinema.model.User;

public class UserController {
	
	    private UserDAO userDAO;

	    public UserController() {
	        userDAO = new UserDAO();
	    }

	    public boolean registerUser(String name, String phone, String email, String password, String role) {

	        User user = new User();

	        user.setName(name);
	        user.setPhone(phone);
	        user.setEmail(email);
	        user.setPassword(password);
	        user.setRole(role);

	        return userDAO.registerUser(user);
	    }

}
